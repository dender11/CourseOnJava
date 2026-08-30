package chain;

public abstract class RequestHandler {

    private RequestHandler nextHandler;

    public RequestHandler setNext(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public void handle(String token, String role, String request) {
        if (check(token, role, request) && nextHandler != null) {
            nextHandler.handle(token, role, request);
        }
    }

    protected abstract boolean check(
            String token,
            String role,
            String request
    );
}