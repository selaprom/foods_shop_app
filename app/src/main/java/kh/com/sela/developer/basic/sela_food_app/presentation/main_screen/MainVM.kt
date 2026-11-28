package kh.com.sela.developer.basic.sela_food_app.presentation.main_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kh.com.sela.developer.basic.sela_food_app.data.base.BaseUiState
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CartResponse
import kh.com.sela.developer.basic.sela_food_app.domain.usecase.cartusecase.GetCartUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class MainVM @Inject constructor(
    private val getCartUseCase: GetCartUseCase,


    ): ViewModel() {
    private val _uiState = MutableStateFlow<BaseUiState<CartResponse>>(BaseUiState.None)

    val uiState = _uiState.asStateFlow()


    fun getCart() {
        viewModelScope.launch {
            getCartUseCase(Unit).collect {
                _uiState.value = it
            }
        }
    }



}