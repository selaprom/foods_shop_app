package kh.com.sela.developer.basic.sela_food_app.navigation

import kh.com.sela.developer.basic.sela_food_app.domain.model.response.AuthUser
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.ProductDto
import kotlinx.serialization.Serializable

//
@Serializable
data class MainScreenRoute(val user: AuthUser)

data object ScreenCartRoute
data object LoginRoute

data object SignupRoute

data object WelcomeRoute


data object SplashRoute
@Serializable
data class ProductDetails( val product: ProductDto)
