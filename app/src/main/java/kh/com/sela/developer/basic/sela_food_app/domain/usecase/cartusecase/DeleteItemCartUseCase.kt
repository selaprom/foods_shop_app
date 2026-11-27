package kh.com.sela.developer.basic.sela_food_app.domain.usecase.cartusecase

import kh.com.sela.developer.basic.sela_food_app.data.base.BaseUiState
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CartResponse
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.DeleteCartResponse
import kh.com.sela.developer.basic.sela_food_app.domain.repository.CartRepository
import kh.com.sela.developer.basic.sela_food_app.domain.usecase.BaseUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class DeleteItemCartUseCase @Inject constructor(
    private val cartRepository: CartRepository

): BaseUseCase<Int, Flow<BaseUiState<DeleteCartResponse>>>() {
    override suspend fun execute(param: Int): Flow<BaseUiState<DeleteCartResponse>> {
        return flow{
            try {
                emit(BaseUiState.Loading)
                val response = cartRepository.deleteItemCart(param)
                if (response.isSuccessful) {
                    emit(BaseUiState.Success(response.body()!!))
                }
            }catch (e: Exception){
                emit(BaseUiState.Error(e.message.toString()))
            }
        }
    }

}