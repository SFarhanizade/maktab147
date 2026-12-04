package ir.maktabsharif.behavioral.observer.youtube;

public class SubscriberImpl implements Subscriber {
    @Override
    public void update(Channel channel) {
        new Thread(() -> IO.println("received video: " + channel.latestVideo().get()))
                .start();
    }
}
