package ir.maktabsharif.creational.abstractfactory;

import ir.maktabsharif.creational.abstractfactory.model.factory.ModelFactory;
import ir.maktabsharif.creational.abstractfactory.model.jpa.JpaModelFactory;
import ir.maktabsharif.creational.abstractfactory.model.kafka.KafkaModelFactory;
import ir.maktabsharif.creational.abstractfactory.service.MessageService;

public class Application {
    void main() {
        String mode = "jpa";
        ModelFactory modelFactory = switch (mode) {
            case "jpa" -> new JpaModelFactory();
            case "kafka" -> new KafkaModelFactory();
            default -> throw new IllegalStateException("Unsupported mode: " + mode);
        };
        MessageService messageService = new MessageService(modelFactory);
        messageService.sendMessage("my message");
    }
}
