package ir.maktabsharif.creational.abstractfactory.model.kafka;

import ir.maktabsharif.creational.abstractfactory.model.Message;
import ir.maktabsharif.creational.abstractfactory.model.Notification;
import ir.maktabsharif.creational.abstractfactory.model.factory.ModelFactory;
import lombok.RequiredArgsConstructor;

import java.util.concurrent.atomic.AtomicLong;

@RequiredArgsConstructor
public class KafkaModelFactory implements ModelFactory {
    private final AtomicLong messageKey = new AtomicLong(1);
    private final AtomicLong notificationKey = new AtomicLong(1);

    @Override
    public Message createMessage(String messageText) {
        return new KafkaMessage("key-" + messageKey.getAndIncrement(), messageText);
    }

    @Override
    public Notification createNotification(String notification) {
        return new KafkaNotification("key-" + notificationKey.getAndIncrement(),notification);
    }
}
