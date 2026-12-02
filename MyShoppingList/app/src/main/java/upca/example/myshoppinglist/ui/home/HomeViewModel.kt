package upca.example.myshoppinglist.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.json.JSONObject
import upca.example.myshoppinglist.TAG
import upca.example.myshoppinglist.models.Kart
import upca.example.myshoppinglist.repositories.KartRepository
import upca.example.myshoppinglist.repositories.ResultWrapper
import java.io.IOException
import javax.inject.Inject


data class HomeViewState (
    var karts : List<Kart> = emptyList(),
    var error : String? = null,
    var isLoading : Boolean = false
    )

@HiltViewModel
class HomeViewModel @Inject constructor(
    val kartRepository: KartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeViewState())
    val uiState: StateFlow<HomeViewState> = _uiState.asStateFlow()

    fun fetchKarts () {
        kartRepository.getAll().onEach {
            resultWrapper ->
           when(resultWrapper){
               is ResultWrapper.Error<*> ->{
                   _uiState.value = _uiState.value.copy(
                       isLoading = false,
                       error =  resultWrapper.message)
               }
               is ResultWrapper.Loading<*> -> {
                   _uiState.value = _uiState.value.copy(
                       isLoading = true,
                       error =  null)
               }
               is ResultWrapper.Success<*> -> {
                   _uiState.value = _uiState.value.copy(
                       karts = resultWrapper.data?:emptyList(),
                       isLoading = false,
                       error =  null)
               }
           }
        }.launchIn(viewModelScope)
    }
}
