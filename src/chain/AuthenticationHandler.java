package chain;

public class AuthenticationHandler extends RequestHandler {

    @Override
    protected boolean check(
            String token,
            String role,
            String request
    ) {
        if (!"valid-token".equals(token)) {
            System.out.println("Authentication failed");
            return false;
        }

        System.out.println("Authentication passed");
        return true;
    }
}