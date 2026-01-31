import com.example.drugsapp.core.network.OpenFdaApi
import com.example.drugsapp.features.searchdrug.data.dataresources.remote.mapper.toDomain
import com.example.drugsapp.features.searchdrug.domain.entities.Drug
import com.example.drugsapp.features.searchdrug.domain.repository.DrugRepository

class DrugRepositoryImpl(
    private val api: OpenFdaApi
) : DrugRepository {

    override suspend fun searchDrug(name: String): List<Drug> {
        val response = api.searchDrug("openfda.brand_name:$name")
        return response.results.map { it.toDomain() }
    }
}
