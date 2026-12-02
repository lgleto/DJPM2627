package upca.example.myshoppinglist.repositories

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import upca.example.myshoppinglist.models.User
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val db: FirebaseFirestore
) {

    fun login(email: String, password: String): Flow<ResultWrapper<User>> = flow<ResultWrapper<User>> {
        try {
            emit(ResultWrapper.Loading())
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user ?: throw Exception("User sign-in failed.")

            val userId = firebaseUser.uid
            val user = User(
                id = userId,
                name = firebaseUser.displayName,
                email = firebaseUser.email
            )

            // Save or update user info in Firestore
            db.collection("users")
                .document(userId)
                .set(user)
                .await()

            emit(ResultWrapper.Success(user))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Login failed"))
        }
    }.flowOn(Dispatchers.IO)

    fun signUp(email: String, password: String, name: String? = null): Flow<ResultWrapper<User>> = flow<ResultWrapper<User>> {
        try {
            emit(ResultWrapper.Loading())
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user ?: throw Exception("User registration failed.")

            val userId = firebaseUser.uid
            val user = User(
                id = userId,
                name = name ?: firebaseUser.displayName,
                email = firebaseUser.email
            )

            db.collection("users")
                .document(userId)
                .set(user)
                .await()

            emit(ResultWrapper.Success(user))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Sign up failed"))
        }
    }.flowOn(Dispatchers.IO)

    fun logout() {
        auth.signOut()
    }

    fun getCurrentFirebaseUser(): FirebaseUser? {
        return auth.currentUser
    }

    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }
}

typealias LoginRepository = AuthRepository
