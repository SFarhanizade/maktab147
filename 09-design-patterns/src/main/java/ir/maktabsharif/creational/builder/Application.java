package ir.maktabsharif.creational.builder;

import ir.maktabsharif.creational.builder.model.eitaa.EitaaMessageBuilder;
import ir.maktabsharif.creational.builder.model.telegram.TelegramMessageBuilder;

import java.time.LocalDateTime;

public class Application {
    void main() {
        String mode = "eitaa";
        MessageBuilderSupplier messageBuilderSupplier = switch (mode) {
            case "telegram" -> TelegramMessageBuilder::new;
            case "eitaa" -> EitaaMessageBuilder::new;
            default -> throw new IllegalStateException("Unsupported mode");
        };
        MessageService messageService = new MessageService(messageBuilderSupplier);
        messageService.sendText("text");
        messageService.sendImage("image");
        messageService.sendVideo("video");
        messageService.sendScheduledText("text", LocalDateTime.of(2024, 10, 1, 10, 0));
        messageService.sendVideoWithCaption("video2","caption2");
    }
}
