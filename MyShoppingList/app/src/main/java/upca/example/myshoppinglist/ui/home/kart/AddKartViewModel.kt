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
import upca.example.myshoppinglist.repositories.KartRepository
import upca.example.myshoppinglist.repositories.ResultWrapper
import javax.inject.Inject

data class AddKartViewState (
    var kartName : String = "",
    var error : String? = null,
    var isLoading : Boolean = false
)

@HiltViewModel
class AddKartViewModel @Inject constructor(
    private val kartRepository: KartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddKartViewState())
    val uiState: StateFlow<AddKartViewState> = _uiState.asStateFlow()

    fun editKartName(name: String){
        _uiState.value = _uiState.value.copy(
            kartName = name)
    }

    fun addKart () {
        val kart = Kart(
            name = _uiState.value.kartName
        )

        kartRepository.add(kart).onEach { result ->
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
