package upca.example.myshoppinglist.repositories

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import upca.example.myshoppinglist.models.User
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val db: FirebaseFirestore
) {

    fun get(userId: String): Flow<ResultWrapper<User>> = flow<ResultWrapper<User>> {
        try {
            emit(ResultWrapper.Loading())
            if (Firebase.auth.currentUser == null) throw Exception("User is not logged in!")

            val doc = db.collection("users")
                .document(userId)
                .get()
                .await()

            if (doc.exists()) {
                val user = doc.toObject(User::class.java)
                if (user != null) {
                    user.id = doc.id
                    emit(ResultWrapper.Success(user))
                } else {
                    emit(ResultWrapper.Error("User not found"))
                }
            } else {
                emit(ResultWrapper.Error("User not found"))
            }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    fun getCurrentUser(): Flow<ResultWrapper<User>> = flow<ResultWrapper<User>> {
        try {
            emit(ResultWrapper.Loading())
            val currentUser = Firebase.auth.currentUser ?: throw Exception("User is not logged in!")

            val doc = db.collection("users")
                .document(currentUser.uid)
                .get()
                .await()

            if (doc.exists()) {
                val user = doc.toObject(User::class.java)
                if (user != null) {
                    user.id = doc.id
                    emit(ResultWrapper.Success(user))
                } else {
                    emit(ResultWrapper.Error("User profile not found"))
                }
            } else {
                emit(ResultWrapper.Error("User profile not found"))
            }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    fun addOrUpdate(user: User): Flow<ResultWrapper<Unit>> = flow<ResultWrapper<Unit>> {
        try {
            emit(ResultWrapper.Loading())
            val currentUser = Firebase.auth.currentUser
            val userId = user.id ?: currentUser?.uid ?: throw Exception("User ID is missing!")

            db.collection("users")
                .document(userId)
                .set(user)
                .await()

            user.id = userId
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)
}
