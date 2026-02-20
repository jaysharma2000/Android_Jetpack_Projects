package com.sharma.bookmyslot_jetpack.repository

import androidx.compose.ui.platform.LocalContext
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.Exclude
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.sharma.bookmyslot_jetpack.model.InterviewSlot
import com.sharma.bookmyslot_jetpack.model.JobSlot
import com.sharma.bookmyslot_jetpack.model.User
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class AuthRepository(private val context: android.content.Context) {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun registerUser(name: String, email: String, password: String): Result<Boolean> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val uid = result.user?.uid ?: throw Exception("User creation failed")

            //for admin registration
            val assignedRole =
                if (email.endsWith("@admin.com", ignoreCase = true)) "Admin" else "User"

            val newUser = User(uid = uid, name = name, email = email, role = assignedRole)

            firestore.collection("users").document(uid).set(newUser).await()

            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserRole(uid: String): String {
        val userDoc = firestore.collection("users").document(uid).get().await()
        return userDoc.getString("role") ?: "User"
    }

    suspend fun loginUser(email: String, password: String): Result<Boolean> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val uid = authResult.user?.uid ?: throw Exception("User not found")

            val userDoc = firestore.collection("users").document(uid).get().await()

            if (userDoc.exists()) {
                Result.success(true)
            } else {
                auth.signOut()
                //android.widget.Toast.makeText(context,"Please enter correct credentials", android.widget.Toast.LENGTH_SHORT).show()
                Result.failure(Exception("User profile does not exist in database"))
            }
        } catch (e: Exception) {

            val errorMessage = when (e) {
                is com.google.firebase.auth.FirebaseAuthInvalidCredentialsException -> "Incorrect email or password"
                is com.google.firebase.auth.FirebaseAuthInvalidUserException -> "User does not exist"
                else -> "Login failed: ${e.localizedMessage}"
            }

            withContext(kotlinx.coroutines.Dispatchers.Main) {
                android.widget.Toast.makeText(
                    context,
                    errorMessage,
                    android.widget.Toast.LENGTH_SHORT
                ).show()
            }
            Result.failure(e)
        }
    }

    suspend fun addJobRole(jobSlot: JobSlot): Result<Boolean> {
        return try {
            val jobId = firestore.collection("jobroles").document().id

            val finalJob = jobSlot.copy(jobId = jobId, adminId = getCurrentUserId() ?: "")

            firestore.collection("jobroles").document(jobId).set(finalJob).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    suspend fun getAllJobs(): Result<List<JobSlot>> {
        return try {
            val snapshot = firestore.collection("jobroles")
                .orderBy("dateAdded", Query.Direction.DESCENDING).get().await()

            val jobs = snapshot.toObjects(JobSlot::class.java)
            Result.success(jobs)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    //to stay logged in after app restart
    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    suspend fun getCurrentUserRole(): String {
        val uid = auth.currentUser?.uid ?: return "User"
        return try {
            val document = firestore.collection("users").document(uid).get().await()
            document.getString("role") ?: "User"
        } catch (E: Exception) {
            "User"
        }
    }

    suspend fun updateJobRole(jobId: String, updatedJob: JobSlot): Result<Unit> {
        return try {
            firestore.collection("jobroles").document(jobId).set(updatedJob).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun bookInterviewSlot(slot: InterviewSlot): Result<Unit> {
        return try {
            val currentUserId =
                auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            val docRef = firestore.collection("interview_slots").document()
            val slotWithId = slot.copy(id = docRef.id, userId = currentUserId)

            docRef.set(slotWithId).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMyInterviewSlots(): Result<List<InterviewSlot>> {
        return try {
            val currentUserId =
                auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            val snapshot =
                firestore.collection("interview_slots").whereEqualTo("userId", currentUserId).get()
                    .await()

            val slots = snapshot.toObjects(InterviewSlot::class.java)
            Result.success(slots)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateInterviewSlot(
        slotId: String,
        updatedInterviewSlot: InterviewSlot
    ): Result<Unit> {
        return try {
            val finalSlot = updatedInterviewSlot.copy(id = slotId)
            firestore.collection("interview_slots").document(slotId).set(finalSlot).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getInterviewSlotsForJobRole(jobRole: String): Result<List<InterviewSlot>> {
        return try {
            val snapshot =
                firestore.collection("interview_slots").whereEqualTo("job_role", jobRole).get().await()
            val slots = snapshot.toObjects(InterviewSlot::class.java)
            Result.success(slots)
        } catch (e: Exception){
            Result.failure(e)
        }
    }

    suspend fun deleteInterviewSlot(slotId : String) : Result<Unit>{
        return try{
            firestore.collection("interview_slots").document(slotId).delete().await()
            Result.success(Unit)
        }catch (e : Exception){
            Result.failure(e)
        }
    }

    suspend fun deleteJobRole(jobID: String, jobTitle: String): Result<Unit>{
         return try{
             val db = FirebaseFirestore.getInstance()
             val batch = db.batch()

             val slotsSnapShot = db.collection("interview_slots")
                 .whereEqualTo("job_role", jobTitle).get().await()

             for(document in slotsSnapShot.documents){
                 batch.delete(document.reference)
             }

             val jobRef = db.collection("jobroles").document(jobID)

             batch.delete(jobRef)
             batch.commit().await()

             //firestore.collection("jobroles").document(jobID).delete().await()
             Result.success(Unit)
         }catch (e: Exception){
             Result.failure(e)
         }
    }

    suspend fun sendPasswordResetEmail(email: String): Result<Boolean>{
        return try{
            auth.sendPasswordResetEmail(email).await()
            Result.success(true)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    suspend fun getUserEmailById(userId: String): String? {
        return try {
            val document = firestore.collection("users").document(userId).get().await()
            document.getString("email")
        } catch (e: Exception) {
            null
        }
    }
}




