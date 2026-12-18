package designpatterns;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Thread-safe lazy initialization-on-demand holder Singleton pattern.
 */
public final class ThreadSafeSingleton {

    private final AtomicLong requestCounter = new AtomicLong(0);

    private ThreadSafeSingleton() {}

    private static final class Holder {
        private static final ThreadSafeSingleton INSTANCE = new ThreadSafeSingleton();
    }

    public static ThreadSafeSingleton getInstance() {
        return Holder.INSTANCE;
    }

    public long nextId() {
        return requestCounter.incrementAndGet();
    }

    public static void main(String[] args) {
        ThreadSafeSingleton s1 = getInstance();
        ThreadSafeSingleton s2 = getInstance();
        System.out.println("Same instance: " + (s1 == s2) + ", Next ID: " + s1.nextId());
    }
}
