package chain;

public class AuthorizationHandler extends RequestHandler {

    @Override
    protected boolean check(
            String token,
            String role,
            String request
    ) {
        if (!"ADMIN".equals(role)) {
            System.out.println("Authorization failed");
            return false;
        }

        System.out.println("Authorization passed");
        return true;
    }
}