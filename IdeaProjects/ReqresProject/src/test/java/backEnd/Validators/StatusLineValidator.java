package backEnd.Validators;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;

public class StatusLineValidator implements ValidationStrategy{

    @Override
    public void validate(Response response, JSONObject expected) {

        String expectedLine = expected.getString("statusLine");
        Assert.assertTrue(response.getStatusLine().contains(expectedLine), "Status line mismatch");
    }
}
