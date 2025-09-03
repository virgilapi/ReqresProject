package backEnd.Validators;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;

public class CreateUserValidator extends BaseValidator{

    @Override
    protected void validateSpecific(Response response, JSONObject expected) {

        if (expected.has("idShouldExist")) {
            Assert.assertTrue(response.jsonPath().getString("id") != null,
                    "Expected id to be present in response");
        }
    }
}
