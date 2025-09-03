package backEnd.Validators;

import io.restassured.response.Response;
import org.json.JSONObject;

public interface ValidationStrategy {
    void validate(Response response, JSONObject expected);
}
