package ir.maktabsharif.creational.builder.model.telegram;

import ir.maktabsharif.creational.builder.model.Message;

import java.time.LocalDateTime;

public class TelegramMessage implements Message {
    private final String text;
    private final Object image;
    private final Object video;
    private final LocalDateTime schedule;

    public TelegramMessage(String text, Object image, Object video, LocalDateTime schedule) {
        this.text = text;
        this.image = image;
        this.video = video;
        this.schedule = schedule;
    }

    @Override
    public String toString() {
        return "TelegramMessage{" +
               "text='" + text + '\'' +
               ", image=" + image +
               ", video=" + video +
               ", schedule=" + schedule +
               '}';
    }
}
