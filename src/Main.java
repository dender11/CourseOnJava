import adapter.LegacyPrinter;
import adapter.Printer;
import adapter.PrinterAdapter;
import builder.User;
import chain.AuthenticationHandler;
import chain.AuthorizationHandler;
import chain.RequestHandler;
import chain.ValidationHandler;
import decorator.BasicNotifier;
import decorator.Notifier;
import decorator.SmsNotifierDecorator;
import decorator.TelegramNotifierDecorator;
import proxy.Image;
import proxy.ImageProxy;
import strategy.CardPaymentStrategy;
import strategy.CashPaymentStrategy;
import strategy.PaymentService;

public class Main {

    public static void main(String[] args) {

        demonstrateStrategy();
        demonstrateChainOfResponsibility();
        demonstrateBuilder();
        demonstrateProxy();
        demonstrateDecorator();
        demonstrateAdapter();
    }

    private static void demonstrateStrategy() {
        System.out.println("=== Strategy ===");

        PaymentService paymentService = new PaymentService();

        paymentService.setPaymentStrategy(
                new CardPaymentStrategy()
        );
        paymentService.pay(1000);

        paymentService.setPaymentStrategy(
                new CashPaymentStrategy()
        );
        paymentService.pay(500);

        System.out.println();
    }

    private static void demonstrateChainOfResponsibility() {
        System.out.println("=== Chain of Responsibility ===");

        RequestHandler authentication =
                new AuthenticationHandler();

        RequestHandler authorization =
                new AuthorizationHandler();

        RequestHandler validation =
                new ValidationHandler();

        authentication
                .setNext(authorization)
                .setNext(validation);

        authentication.handle(
                "valid-token",
                "ADMIN",
                "Create user"
        );

        System.out.println();
    }

    private static void demonstrateBuilder() {
        System.out.println("=== Builder ===");

        User user = new User.Builder()
                .setName("Danila")
                .setAge(25)
                .setEmail("danila@example.com")
                .setPhone("+123456789")
                .build();

        System.out.println(user);

        System.out.println();
    }

    private static void demonstrateProxy() {
        System.out.println("=== Proxy ===");

        Image image = new ImageProxy("photo.jpg");

        image.display();
        image.display();

        System.out.println();
    }

    private static void demonstrateDecorator() {
        System.out.println("=== Decorator ===");

        Notifier notifier =
                new TelegramNotifierDecorator(
                        new SmsNotifierDecorator(
                                new BasicNotifier()
                        )
                );

        notifier.send("Server is unavailable");

        System.out.println();
    }

    private static void demonstrateAdapter() {
        System.out.println("=== Adapter ===");

        Printer printer =
                new PrinterAdapter(
                        new LegacyPrinter()
                );

        printer.print("Hello from adapter");
    }
}