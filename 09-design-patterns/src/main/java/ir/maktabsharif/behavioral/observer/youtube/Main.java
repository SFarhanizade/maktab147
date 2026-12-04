package ir.maktabsharif.behavioral.observer.youtube;

public class Main {
    void main() {
        Publisher publisher = new Publisher();

        publisher.subscribe("devops", new SubscriberImpl());
        publisher.subscribe("java", channel -> IO.println("SubscriberA state: " + channel.latestVideo().get()));
        publisher.subscribe("learn_english", channel -> IO.println("SubscriberB state: " + channel.latestVideo().get()));
        publisher.subscribe("java", channel -> IO.println("SubscriberC state: " + channel.latestVideo().get()));
        publisher.subscribe("devops", channel -> IO.println("SubscriberD state: " + channel.latestVideo().get()));

        publisher.updateState("java", "java video");
        publisher.updateState("learn_english", "grammar video");
        publisher.updateState("devops", "jenkins project");
    }
}
