package ir.maktabsharif.creational.abstractfactory.service;

import ir.maktabsharif.creational.abstractfactory.model.Message;
import ir.maktabsharif.creational.abstractfactory.model.Notification;
import ir.maktabsharif.creational.abstractfactory.model.factory.ModelFactory;

public class MessageService {
    private final ModelFactory modelFactory;

    public MessageService(ModelFactory modelFactory) {
        this.modelFactory = modelFactory;
    }

    public void sendMessage(String messageText) {
        Message message = modelFactory.createMessage(messageText);
        Notification notification = modelFactory.createNotification(messageText);
        IO.println("Message sent: " + message);
        IO.println("Notification sent: " + notification);
    }
}
