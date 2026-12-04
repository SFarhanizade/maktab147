package ir.maktabsharif.behavioral.observer.pushmodel;

public class Main {
    void main() {
        Publisher publisher = new Publisher();

        publisher.subscribe(new SubscriberImpl());
        publisher.subscribe(state -> IO.println("SubscriberA state: " + state));
        publisher.subscribe(state -> IO.println("SubscriberB state: " + state));
        publisher.subscribe(state -> IO.println("SubscriberC state: " + state));
        publisher.subscribe(state -> IO.println("SubscriberD state: " + state));

        publisher.updateState("first state");
        publisher.updateState("second state");
    }
}
