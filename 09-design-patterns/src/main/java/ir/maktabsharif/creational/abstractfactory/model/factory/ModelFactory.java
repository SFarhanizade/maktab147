package ir.maktabsharif.creational.abstractfactory.model.factory;

import ir.maktabsharif.creational.abstractfactory.model.Message;
import ir.maktabsharif.creational.abstractfactory.model.Notification;

public interface ModelFactory {
    Message createMessage(String messageText);

    Notification createNotification(String notification);
}
