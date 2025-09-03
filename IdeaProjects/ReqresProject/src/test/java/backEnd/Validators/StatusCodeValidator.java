package backEnd.Validators;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;

public class StatusCodeValidator implements ValidationStrategy{

    @Override
    public void validate(Response response, JSONObject expected) {

        int expectedCode = expected.getInt("statusCode");
        Assert.assertEquals(response.getStatusCode(), expectedCode, "Status code mismatch");
    }
}
