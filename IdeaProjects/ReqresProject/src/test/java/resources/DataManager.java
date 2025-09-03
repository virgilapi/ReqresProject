package resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

public class DataManager {
// un reader pentru fisierele JSON
    private final JSONObject template;
    private final JSONObject testCases;

    public DataManager(String templatePath, String testDataPath) {
        this.template = loadJson(templatePath);
        this.testCases = loadJson(testDataPath);
    }

    private JSONObject loadJson(String path) {
        InputStream is = getClass().getClassLoader().getResourceAsStream(path);
        if (is == null) throw new RuntimeException("File not found: " + path);
        return new JSONObject(new JSONTokener(is));
    }

    public JSONObject getRequestBody(String testCaseName) {
        JSONObject caseData = testCases.getJSONObject(testCaseName).getJSONObject("inputValues");
        JSONObject merged = new JSONObject(template.toString());

        for (Iterator<String> it = caseData.keys(); it.hasNext(); ) {
            String key = it.next();
            String value = caseData.getString(key);
            String placeholder = "#" + key;
            merged.keySet().forEach(field -> {
                String fieldValue = merged.getString(field);
                if (fieldValue.contains(placeholder)) {
                    merged.put(field, value);
                }
            });
        }
        return merged;
    }

    public JSONObject getExpected(String testCaseName) {
        return testCases.getJSONObject(testCaseName).getJSONObject("expected");
    }

    public Iterator<String> getAllTestCases() {
        return testCases.keys();
    }
}
