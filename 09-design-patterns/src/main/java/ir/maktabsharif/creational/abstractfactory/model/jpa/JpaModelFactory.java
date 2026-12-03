package ir.maktabsharif.creational.abstractfactory.model.jpa;

import ir.maktabsharif.creational.abstractfactory.model.Message;
import ir.maktabsharif.creational.abstractfactory.model.Notification;
import ir.maktabsharif.creational.abstractfactory.model.factory.ModelFactory;

import java.util.concurrent.atomic.AtomicInteger;

public class JpaModelFactory implements ModelFactory {
    private final AtomicInteger messageId = new AtomicInteger(1);
    private final AtomicInteger notificationId = new AtomicInteger(1);

    @Override
    public Message createMessage(String messageText) {
        var message = new JpaMessage(messageText);
        message.setId(messageId.getAndIncrement());
        return message;
    }

    @Override
    public Notification createNotification(String notification) {
        var jpaNotification = new JpaNotification(notification);
        jpaNotification.setId(notificationId.getAndIncrement());
        return jpaNotification;
    }
}
