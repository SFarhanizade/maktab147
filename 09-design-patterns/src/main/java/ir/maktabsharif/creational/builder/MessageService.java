package ir.maktabsharif.creational.builder;

import ir.maktabsharif.creational.builder.model.Message;
import ir.maktabsharif.creational.builder.model.MessageBuilder;

import java.time.LocalDateTime;

public class MessageService {
    private final MessageBuilderSupplier messageBuilderSupplier;

    public MessageService(MessageBuilderSupplier messageBuilderSupplier) {
        this.messageBuilderSupplier = messageBuilderSupplier;
    }

    public void sendText(String text) {
        MessageBuilder messageBuilder = messageBuilderSupplier.get();
        Message message = messageBuilder
                .addText(text)
                .build();

        print(message);
    }

    public void sendImage(Object image) {
        Message message = messageBuilderSupplier.get()
                .addImage(image)
                .build();

        print(message);
    }

    public void sendVideo(Object video) {
        Message message = messageBuilderSupplier.get()
                .addVideo(video)
                .build();

        print(message);
    }

    public void sendVideoWithCaption(Object video,String caption) {
        Message message = messageBuilderSupplier.get()
                .addVideo(video)
                .addImage(null)
                .addText(caption)
                .build();

        print(message);
    }

    public void sendScheduledText(String text, LocalDateTime scheduledTime) {
        Message message = messageBuilderSupplier.get()
                .addText(text)
                .addSchedule(scheduledTime)
                .build();

        print(message);
    }

    private void print(Message message) {
        IO.println("Sending message: " + message);
    }
}
