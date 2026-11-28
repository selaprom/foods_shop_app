package kh.com.sela.developer.basic.sela_food_app.Util

import kh.com.sela.developer.basic.sela_food_app.domain.model.response.AuthUser

sealed interface AppStartDestination {
    data object Loading : AppStartDestination
    data object Welcome : AppStartDestination
    data object Login : AppStartDestination
    data class Main(val user: AuthUser) : AppStartDestination
}