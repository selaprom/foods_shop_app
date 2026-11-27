package kh.com.sela.developer.basic.sela_food_app.data.remote.api

import kh.com.sela.developer.basic.sela_food_app.domain.model.request.AddToCartParams
import kh.com.sela.developer.basic.sela_food_app.domain.model.request.CheckoutRequest
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.ApiResponse
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CartItemDto
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CartItemResponse
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CartResponse
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CheckoutResponse
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.DeleteCartResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CartService{
    @POST("cart")
    suspend fun addToCart(@Body request: AddToCartParams): Response<CartItemResponse>

    @GET("cart")
    suspend fun getCartItems(): Response<CartResponse>



    @POST("checkout")
    suspend fun checkout(@Body body: CheckoutRequest): Response<CheckoutResponse>

    @DELETE("cart/{id}")
    suspend fun deleteItemCart(@Path("id") id: Int): Response<DeleteCartResponse>

}