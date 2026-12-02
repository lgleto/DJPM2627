package upca.example.myshoppinglist.repositories

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import upca.example.myshoppinglist.models.Product
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val db: FirebaseFirestore
) {

    fun getAll(kartId: String): Flow<ResultWrapper<List<Product>>> = callbackFlow<ResultWrapper<List<Product>>> {
        trySend(ResultWrapper.Loading())
        if (Firebase.auth.currentUser == null) {
            trySend(ResultWrapper.Error("User is not logged in!"))
            close()
            return@callbackFlow
        }

        val listener = db.collection("karts")
            .document(kartId)
            .collection("products")
            .addSnapshotListener { snapshots, exception ->
                if (exception != null) {
                    trySend(ResultWrapper.Error(exception.localizedMessage ?: "Unknown error"))
                    return@addSnapshotListener
                }

                if (snapshots != null) {
                    val products = ArrayList<Product>()
                    for (doc in snapshots) {
                        val product = doc.toObject(Product::class.java)
                        product.id = doc.id
                        products.add(product)
                    }
                    trySend(ResultWrapper.Success(products))
                }
            }

        awaitClose {
            listener.remove()
        }
    }.flowOn(Dispatchers.IO)

    fun get(kartId: String, productId: String): Flow<ResultWrapper<Product>> = flow<ResultWrapper<Product>> {
        try {
            emit(ResultWrapper.Loading())
            if (Firebase.auth.currentUser == null) throw Exception("User is not logged in!")

            val doc = db.collection("karts")
                .document(kartId)
                .collection("products")
                .document(productId)
                .get()
                .await()

            if (doc.exists()) {
                val product = doc.toObject(Product::class.java)
                if (product != null) {
                    product.id = doc.id
                    emit(ResultWrapper.Success(product))
                } else {
                    emit(ResultWrapper.Error("Product not found"))
                }
            } else {
                emit(ResultWrapper.Error("Product not found"))
            }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    fun add(kartId: String, product: Product): Flow<ResultWrapper<Unit>> = flow<ResultWrapper<Unit>> {
        try {
            emit(ResultWrapper.Loading())
            if (Firebase.auth.currentUser == null) throw Exception("User is not logged in!")

            val docRef = db.collection("karts")
                .document(kartId)
                .collection("products")
                .add(product)
                .await()

            product.id = docRef.id
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    fun update(kartId: String, product: Product): Flow<ResultWrapper<Unit>> = flow<ResultWrapper<Unit>> {
        try {
            emit(ResultWrapper.Loading())
            if (Firebase.auth.currentUser == null) throw Exception("User is not logged in!")
            val productId = product.id ?: throw Exception("Product ID is required for update")

            db.collection("karts")
                .document(kartId)
                .collection("products")
                .document(productId)
                .set(product)
                .await()

            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    fun updateChecked(kartId: String, productId: String, checked: Boolean): Flow<ResultWrapper<Unit>> = flow<ResultWrapper<Unit>> {
        try {
            emit(ResultWrapper.Loading())
            if (Firebase.auth.currentUser == null) throw Exception("User is not logged in!")

            db.collection("karts")
                .document(kartId)
                .collection("products")
                .document(productId)
                .update("checked", checked)
                .await()

            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)
}
