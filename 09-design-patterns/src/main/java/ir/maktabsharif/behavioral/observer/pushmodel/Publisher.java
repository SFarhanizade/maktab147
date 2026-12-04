package ir.maktabsharif.behavioral.observer.pushmodel;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Publisher {
    private final List<Subscriber> subscribers = new ArrayList<>();
    private Supplier<String> messageSupplier;

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(messageSupplier.get());
        }
    }

    public void updateState(String state) {
        this.messageSupplier = () -> {
            sleep();
            return state;
        };
        notifySubscribers();
    }

    private void sleep() {
        try {
            Thread.sleep(10_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
