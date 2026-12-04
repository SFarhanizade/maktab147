package ir.maktabsharif.behavioral.observer.pullmodel;

import java.util.function.Supplier;

public class SubscriberImpl implements Subscriber {
    private final String name;

    public SubscriberImpl(String name) {
        this.name = name;
    }

    @Override
    public void update(Supplier<String> stateSupplier) {
        IO.println(name + ": notification received");
        new Thread(() -> IO.println(name+": getting " + stateSupplier.get()))
                .start();
    }
}
