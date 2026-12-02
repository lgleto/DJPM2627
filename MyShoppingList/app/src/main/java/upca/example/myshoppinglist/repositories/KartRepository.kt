package upca.example.myshoppinglist.repositories

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import upca.example.myshoppinglist.TAG
import upca.example.myshoppinglist.models.Kart
import javax.inject.Inject

class KartRepository @Inject constructor(
    private val db : FirebaseFirestore
) {

    fun getAll() : Flow<ResultWrapper<List<Kart>>> = flow<ResultWrapper<List<Kart>>> {
        try {
            emit(ResultWrapper.Loading())
            val currentUser = Firebase.auth.currentUser
            val userId = currentUser ?: throw Exception("User is not logged in!")

            val result = db.collection("karts")
                .whereArrayContains("userIds", userId.uid)
                .get()
                .await()

            val karts = ArrayList<Kart>()
            for (doc in result!!) {
                val kart = doc.toObject(Kart::class.java)
                kart.id = doc.id
                karts.add(kart)
            }
            emit( ResultWrapper.Success(karts))
        }catch (e: Exception){
            emit( ResultWrapper.Error(e.localizedMessage))
        }
    }.flowOn(Dispatchers.IO)

    fun get(kartId :String) : Kart?{

        return null
    }

    fun add(kart:Kart) {

    }
}