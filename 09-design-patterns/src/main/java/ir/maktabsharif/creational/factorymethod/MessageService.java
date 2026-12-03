package ir.maktabsharif.creational.factorymethod;

import ir.maktabsharif.creational.factorymethod.model.Message;
import ir.maktabsharif.creational.factorymethod.model.factory.MessageFactory;

public class MessageService {
    private final MessageFactory messageFactory;
    private final MessageRepository repository;

    public MessageService(MessageFactory messageFactory, MessageRepository repository) {
        this.messageFactory = messageFactory;
        this.repository = repository;
    }

    public void sendMessage(String messageText) {
        Message message = messageFactory.createMessage(messageText);
        repository.save(message);
        IO.println("Message sent: " + message);
    }
}
