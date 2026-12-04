package ir.maktabsharif.behavioral.observer.pullmodel;

public class Main {
    void main() {
        Publisher publisher = new Publisher();

        publisher.subscribe(new SubscriberImpl("A"));
        publisher.subscribe(new SubscriberImpl("B"));
        publisher.subscribe(new SubscriberImpl("C"));
        publisher.subscribe(new SubscriberImpl("D"));

        IO.println("update state1");
        publisher.updateState(() -> {
            sleep();
            return "state1";
        });
        IO.println("state1 notified");


        IO.println("update state2");
        publisher.updateState(() -> {
            sleep();
            return "state2";
        });
        IO.println("state2 notified");
    }

    private static void sleep() {
        try {
            Thread.sleep(10_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
