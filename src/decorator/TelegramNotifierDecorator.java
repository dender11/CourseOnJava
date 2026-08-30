package decorator;

public class TelegramNotifierDecorator extends NotifierDecorator {

    public TelegramNotifierDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Telegram notification: " + message);
    }
}