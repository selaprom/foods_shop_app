package kh.com.sela.developer.basic.sela_food_app.domain.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchProductResponse(
    val message: String,
    val data: List<SearchProduct>
)

@Serializable
data class SearchProduct(
    val id: Int,
    @SerialName("category_id")
    val categoryId: Int,
    val category: String,
    val name: String,
    val description: String,
    val price: String,
    @SerialName("image_url")
    val imageUrl: String,
    val stock: Int,
    @SerialName("is_available")
    val isAvailable: Boolean
){
    fun toProductDto(): ProductDto{
        return ProductDto(
            id = id,
            categoryId = categoryId,
            category = category,
            name = name,
            description = description,
            price = price,
            imageUrl = imageUrl,
            stock = stock,
            isAvailable = isAvailable)
    }
}