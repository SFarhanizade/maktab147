package ir.maktabsharif.creational.builder.model.telegram;

import ir.maktabsharif.creational.builder.model.Message;
import ir.maktabsharif.creational.builder.model.MessageBuilder;

import java.time.LocalDateTime;

public class TelegramMessageBuilder implements MessageBuilder {
    private String text;
    private Object image;
    private Object video;
    private LocalDateTime schedule;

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
        this.schedule = schedule;
        return this;
    }

    @Override
    public Message build() {
        return new TelegramMessage(text, image, video, schedule);
    }
}
