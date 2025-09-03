package tests;

import backEnd.Validators.BaseValidator;
import backEnd.Validators.ValidatorFactory;
import backEnd.services.UsersServices;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import resources.DataManager;
import resources.accountCreate.DataPath;
import resources.accountCreate.TestCases;

public class CreateUserTest {

    @Test
    public void testFlexibleCases() {
        DataManager dataManager = new DataManager(
                DataPath.TEMPLATE_USER.getPath(),
                DataPath.TESTCASES_USER.getPath()
        );
        UsersServices usersServices = new UsersServices("https://reqres.in/");

        // aleg manual ce cazuri rulez
        TestCases[] selectedCases = {
                TestCases.HAPPY,
                TestCases.MISSING_EMAIL,
                TestCases.INVALID_PASSWORD
        };

        for (TestCases testCase : selectedCases) {
            JSONObject requestBody = dataManager.getRequestBody(testCase.getName());
            JSONObject expected = dataManager.getExpected(testCase.getName());

            Response response = usersServices.createUser(requestBody, "reqres-free-v1");

            BaseValidator validator = ValidatorFactory.getValidator("createUser");
            validator.validate(response, expected);
        }
    }
}
