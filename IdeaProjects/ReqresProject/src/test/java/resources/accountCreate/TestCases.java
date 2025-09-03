package resources.accountCreate;

public enum TestCases {

    HAPPY("testCaseCreateAccountHappy"),
    MISSING_EMAIL("testCaseCreateAccountMissingEmail"),
    INVALID_PASSWORD("testCaseCreateAccountInvalidPassword");

    private final String name;

    TestCases(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
