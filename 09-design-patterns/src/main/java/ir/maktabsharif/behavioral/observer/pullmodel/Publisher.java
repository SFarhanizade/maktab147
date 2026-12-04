package ir.maktabsharif.behavioral.observer.pullmodel;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Publisher {
    private final List<Subscriber> subscribers = new ArrayList<>();
    private Supplier<String> stateSupplier;

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(stateSupplier);
        }
    }

    public void updateState(Supplier<String> stateSupplier) {
        this.stateSupplier = stateSupplier;
        notifySubscribers();
    }
}
