package kh.com.sela.developer.basic.sela_food_app.domain.usecase.productusecase

import kh.com.sela.developer.basic.sela_food_app.data.base.BaseUiState
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.SearchProductResponse
import kh.com.sela.developer.basic.sela_food_app.domain.repository.ProductRepository
import kh.com.sela.developer.basic.sela_food_app.domain.usecase.BaseUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class SearchProductUseCase @Inject constructor(
    private val productRepository: ProductRepository
) : BaseUseCase<String, Flow<BaseUiState<SearchProductResponse>>>() {
    override suspend fun execute(param: String): Flow<BaseUiState<SearchProductResponse>> = flow {
        emit(BaseUiState.Loading)
        try {
            val response = productRepository.searchProducts(param)
            if (response.isSuccessful) {
                response.body()
                    ?.let { emit(BaseUiState.Success(it)) }
                    ?: emit(BaseUiState.Error("Response body is null"))
            } else {
                emit(BaseUiState.Error("Error ${response.code()}: ${response.message()}"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            emit(BaseUiState.Error(e.message ?: "Unknown error"))
        }
    }

    }