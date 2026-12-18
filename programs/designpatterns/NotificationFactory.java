package designpatterns;

/**
 * Factory pattern creating channel-specific notification senders.
 */
public class NotificationFactory {

    public enum Channel { EMAIL, SMS, PUSH }

    public interface Notifier {
        String send(String recipient, String message);
    }

    public static Notifier create(Channel channel) {
        if (channel == null) {
            throw new IllegalArgumentException("Channel cannot be null.");
        }
        return switch (channel) {
            case EMAIL -> (to, msg) -> "[EMAIL -> " + to + "] " + msg;
            case SMS -> (to, msg) -> "[SMS -> " + to + "] " + msg;
            case PUSH -> (to, msg) -> "[PUSH -> " + to + "] " + msg;
        };
    }

    public static void main(String[] args) {
        Notifier email = create(Channel.EMAIL);
        System.out.println(email.send("dev@example.com", "Deployment succeeded"));
    }
}
