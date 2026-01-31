data class DrugResponse(
    val results: List<DrugResult>
)

data class DrugResult(
    val openfda: OpenFda?,
    val indications_and_usage: List<String>?,
    val warnings: List<String>?,
    val adverse_reactions: List<String>?,
    val food_safety_warning: List<String>?
)

data class OpenFda(
    val brand_name: List<String>?
)
