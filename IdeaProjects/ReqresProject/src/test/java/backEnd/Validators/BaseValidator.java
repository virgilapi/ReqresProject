package backEnd.Validators;

import io.restassured.response.Response;
import org.json.JSONObject;

import java.util.Iterator;

public abstract class BaseValidator {

    public final void validate(Response response, JSONObject expected) {
        // validări comune
        validateCommon(response, expected);

        // validări specifice lăsate la copii
        validateSpecific(response, expected);
    }

    private void validateCommon(Response response, JSONObject expected) {
        Iterator<String> keys = expected.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            ValidationStrategy validator = ValidationFactory.getValidator(key);
            validator.validate(response, expected);
        }
    }

    protected abstract void validateSpecific(Response response, JSONObject expected);
}
