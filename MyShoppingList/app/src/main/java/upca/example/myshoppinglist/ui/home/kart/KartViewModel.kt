package upca.example.myshoppinglist.ui.home.kart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import upca.example.myshoppinglist.models.Kart
import upca.example.myshoppinglist.models.Product
import upca.example.myshoppinglist.repositories.KartRepository
import upca.example.myshoppinglist.repositories.ProductRepository
import upca.example.myshoppinglist.repositories.ResultWrapper
import javax.inject.Inject

data class KartViewState (
    var kart: Kart? = null,
    var products : List<Product> = emptyList(),
    var error : String? = null,
    var isLoading : Boolean = false
)

@HiltViewModel
class KartViewModel @Inject constructor(
    private val kartRepository: KartRepository,
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(KartViewState())
    val uiState: StateFlow<KartViewState> = _uiState.asStateFlow()

    var kartId : String? = null

    fun fetchKart (kartId: String) {
        this.kartId = kartId

        kartRepository.get(kartId).onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true,
                        error = null
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        kart = result.data,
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

        productRepository.getAll(kartId).onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = true,
                        error = null
                    )
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        products = result.data ?: emptyList(),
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

    fun updateProduct(productId: String, checked: Boolean){
        val currentKartId = kartId ?: return
        productRepository.updateChecked(currentKartId, productId, checked).onEach { result ->
            when (result) {
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(error = result.message)
                }
                else -> {}
            }
        }.launchIn(viewModelScope)
    }
}
