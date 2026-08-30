package chain;

public class ValidationHandler extends RequestHandler {

    @Override
    protected boolean check(
            String token,
            String role,
            String request
    ) {
        if (request == null || request.isBlank()) {
            System.out.println("Validation failed");
            return false;
        }

        System.out.println("Validation passed");
        return true;
    }
}