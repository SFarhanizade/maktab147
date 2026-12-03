package ir.maktabsharif.creational.factorymethod;

import ir.maktabsharif.creational.factorymethod.model.factory.JpaMessageFactory;
import ir.maktabsharif.creational.factorymethod.model.factory.KafkaMessageFactory;
import ir.maktabsharif.creational.factorymethod.model.factory.MessageFactory;

public class Application {
    void main() {
        String mode = "kafka";
        MessageFactory messageFactory = switch (mode) {
            case "jpa" -> new JpaMessageFactory();
            case "kafka" -> new KafkaMessageFactory("messages");
            default -> throw new IllegalStateException("Unsupported mode: " + mode);
        };

        MessageRepository messageRepository = switch (mode) {
            case "jpa" -> new MessageJpaRepository();
            case "kafka" -> new MessageKafkaRepository();
            default -> throw new IllegalStateException("Unsupported mode: " + mode);
        };

        MessageService messageService = new MessageService(messageFactory, messageRepository);
        messageService.sendMessage("my message");
    }
}
