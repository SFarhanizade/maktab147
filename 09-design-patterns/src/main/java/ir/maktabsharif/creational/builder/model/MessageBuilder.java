package ir.maktabsharif.creational.builder.model;

import java.time.LocalDateTime;

public interface MessageBuilder {
    MessageBuilder addText(String text);

    MessageBuilder addImage(Object image);

    MessageBuilder addVideo(Object video);

    MessageBuilder addSchedule(LocalDateTime schedule);

    Message build();
}
