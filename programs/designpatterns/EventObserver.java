package designpatterns;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Observer / Pub-Sub event bus supporting typed topic subscription, unsubscription, and dispatch.
 */
public class EventObserver {

    private final Map<String, List<Consumer<String>>> listeners = new HashMap<>();

    public void subscribe(String topic, Consumer<String> listener) {
        if (topic == null || topic.isBlank() || listener == null) {
            throw new IllegalArgumentException("Topic and listener are required.");
        }
        listeners.computeIfAbsent(topic, k -> new ArrayList<>()).add(listener);
    }

    public void unsubscribe(String topic, Consumer<String> listener) {
        List<Consumer<String>> list = listeners.get(topic);
        if (list != null) {
            list.remove(listener);
        }
    }

    public int publish(String topic, String payload) {
        List<Consumer<String>> list = listeners.get(topic);
        if (list == null || list.isEmpty()) {
            return 0;
        }
        for (Consumer<String> listener : new ArrayList<>(list)) {
            listener.accept(payload);
        }
        return list.size();
    }

    public static void main(String[] args) {
        EventObserver bus = new EventObserver();
        bus.subscribe("orders", msg -> System.out.println("Audit: " + msg));
        bus.publish("orders", "Order #104 created");
    }
}
