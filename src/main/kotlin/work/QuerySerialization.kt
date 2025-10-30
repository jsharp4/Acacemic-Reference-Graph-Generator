package work

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Meta(
    val count: Int,
    val page: Int,
    @SerialName("per_page") val perPage: Int
)

@Serializable
data class OpenAlexResponse(
    val meta: Meta,
    val results: List<Work>
)