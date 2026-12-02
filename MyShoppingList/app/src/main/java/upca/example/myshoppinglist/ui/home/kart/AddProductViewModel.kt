package upca.example.myshoppinglist.ui.home.kart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.myshoppinglist.models.Product
import upca.example.myshoppinglist.repositories.ProductRepository
import upca.example.myshoppinglist.repositories.ResultWrapper
import javax.inject.Inject

data class AddProductViewState (
    var productName : String = "",
    var productQuantity : Double = 0.0,
    var error : String? = null,
    var isLoading : Boolean = false
)

@HiltViewModel
class AddProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddProductViewState())
    val uiState: StateFlow<AddProductViewState> = _uiState.asStateFlow()

    fun editProductName(name: String){
        _uiState.value = _uiState.value.copy(
            productName = name)
    }

    fun editProductQuantity(value: Double){
        _uiState.value = _uiState.value.copy(
            productQuantity = value)
    }

    fun fetchProduct(kartId: String, productId: String) {
        productRepository.get(kartId, productId).onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true,
                        error = null
                    )
                }
                is ResultWrapper.Success -> {
                    val product = result.data
                    _uiState.value = _uiState.value.copy(
                        productName = product?.name ?: "",
                        productQuantity = product?.quantity ?: 0.0,
                        isLoading = false,
                        error = null
                    )
                }
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun addProduct(kartId: String, productId: String? = null) {
        val product = Product(
            id = productId,
            name = _uiState.value.productName,
            quantity = _uiState.value.productQuantity,
            checked = false
        )

        val flow = if (productId != null && productId != "null") {
            productRepository.update(kartId, product)
        } else {
            productRepository.add(kartId, product)
        }

        flow.onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true,
                        error = null
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = null
                    )
                }
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}
