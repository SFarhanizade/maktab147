package ir.maktabsharif.behavioral.observer.youtube;

import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class Publisher {
    private final Map<String, Channel> channels = Map.of(
            "java", new Channel("java"),
            "learn_english", new Channel("learn_english"),
            "devops", new Channel("devops")
    );

    public void subscribe(String channel, Subscriber subscriber) {
        channels.get(channel)
                .subscribers()
                .add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {

    }

    public void notifySubscribers(Channel channel) {
        for (Subscriber subscriber : channel.subscribers()) {
            subscriber.update(channel);
        }
    }

    public void updateState(String channelName, String latestVideo) {
        Channel channel = channels.get(channelName);
        channel.setLatestVideo(latestVideo);
        notifySubscribers(channel);
    }
}


