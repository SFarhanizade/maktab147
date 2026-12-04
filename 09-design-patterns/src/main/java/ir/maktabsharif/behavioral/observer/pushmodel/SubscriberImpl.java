package ir.maktabsharif.behavioral.observer.pushmodel;

public class SubscriberImpl implements Subscriber {
    @Override
    public void update(String state) {
        new Thread(() -> IO.println("state: " + state))
                .start();
    }
}
