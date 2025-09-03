package backEnd.Validators;

public class ValidatorFactory {

    public static BaseValidator getValidator(String serviceName) {

        switch (serviceName) {
            case "createUser":
                return new CreateUserValidator();
            // alte servicii => alți validatori
            default:
                throw new IllegalArgumentException("No validator for service: " + serviceName);
        }
    }
}
