package ir.maktabsharif.creational.builder.model.eitaa;

import ir.maktabsharif.creational.builder.model.Message;
import ir.maktabsharif.creational.builder.model.MessageBuilder;

import java.time.LocalDateTime;

public class EitaaMessageBuilder implements MessageBuilder {
    private String text;
    private Object image;
    private Object video;

    @Override
    public MessageBuilder addText(String text) {
        this.text = text;
        return this;
    }

    @Override
    public MessageBuilder addImage(Object image) {
        this.image = image;
        return this;
    }

    @Override
    public MessageBuilder addVideo(Object video) {
        this.video = video;
        return this;
    }

    @Override
    public MessageBuilder addSchedule(LocalDateTime schedule) {
        throw new UnsupportedOperationException("Schedule is not supported in Eitaa.");
    }

    @Override
    public Message build() {
        return new EitaaMessage(text,image,video);
    }
}
