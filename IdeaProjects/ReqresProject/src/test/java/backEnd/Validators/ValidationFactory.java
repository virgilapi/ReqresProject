package backEnd.Validators;

import java.util.HashMap;
import java.util.Map;

public class ValidationFactory {

    private static final Map<String, Class<? extends ValidationStrategy>> strategies = new HashMap<>();

    static {
        strategies.put("statusCode", StatusCodeValidator.class);
        strategies.put("statusLine", StatusLineValidator.class);
        // aici mai poți adăuga validatori noi (ex. bodyValidator etc.)
    }

    public static ValidationStrategy getValidator(String key) {
        Class<? extends ValidationStrategy> strategyClass = strategies.get(key);
        if (strategyClass == null) {
            throw new IllegalArgumentException("No validator found for key: " + key);
        }
        try {
            return strategyClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Error creating validator for key: " + key, e);
        }
    }
}
