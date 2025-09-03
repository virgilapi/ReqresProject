package backEnd.services;

import backEnd.client.RestClient;
import backEnd.endPoints.EndPoints;
import io.restassured.response.Response;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;

public class UsersServices {

    private final RestClient restClient;

    public UsersServices(String baseUri){
        this.restClient = new RestClient(baseUri);
    }


    public Response createUser(JSONObject body, String token){
        return given()
                .spec(restClient.getRequestSpecification())
                .header("x-api-key",token)
                .body(body.toString())
                .post(EndPoints.CREATE_USER);
    }
}
