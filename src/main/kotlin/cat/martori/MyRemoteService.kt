package cat.martori

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.QueryParam


@RegisterRestClient(baseUri = "https://stage.code.quarkus.io/api")
interface MyRemoteService {

    @GET
    @Path("/extensions")
    suspend fun getExtensionsById(@QueryParam("id") id: String = "io.quarkus:quarkus-mongodb-client"): Extension

    data class Extension(val id: String, val name: String, val shortName: String, val keywords: List<String>)
}
