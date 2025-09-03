package resources.accountCreate;

public enum DataPath {

    TEMPLATE_USER("accountCreateTemplate.json"),
    TESTCASES_USER("accountCreateData.json");

    private final String filePath;

    DataPath(String filePath) {
        this.filePath = filePath;
    }

    public String getPath() {
        return filePath;
    }
}
