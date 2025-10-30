package work

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Work(
    val id: String,
    @SerialName("display_name") val title: String,
    @SerialName("publication_year") val publicationYear: Int,
    @SerialName("referenced_works") val refs: Set<String>,
    @SerialName("ids") val ids: IDs
)

@Serializable
data class IDs(
    val doi: String? = null
)