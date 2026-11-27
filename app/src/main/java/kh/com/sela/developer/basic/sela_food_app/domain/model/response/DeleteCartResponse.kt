package kh.com.sela.developer.basic.sela_food_app.domain.model.response

import kotlinx.serialization.Serializable

@Serializable
data class DeleteCartResponse(
    val success: Boolean,
    val message: String? = null
)