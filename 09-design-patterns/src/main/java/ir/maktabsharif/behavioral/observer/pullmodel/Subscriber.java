package ir.maktabsharif.behavioral.observer.pullmodel;

import java.util.function.Supplier;

public interface Subscriber {
    void update(Supplier<String> stateSupplier);
}
