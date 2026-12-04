package ir.maktabsharif.behavioral.observer.youtube;

import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@Getter
@Accessors(fluent = true)
public class Channel {
    private final String name;
    private final List<Subscriber> subscribers;
    private Supplier<String> latestVideo;

    Channel(String name) {
        this.name = name;
        this.latestVideo = () -> null;
        this.subscribers = new ArrayList<>();
    }

    public void setLatestVideo(String latestVideo) {
        this.latestVideo = () -> latestVideo;
    }
}