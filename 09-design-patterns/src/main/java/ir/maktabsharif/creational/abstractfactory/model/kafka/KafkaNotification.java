package ir.maktabsharif.creational.abstractfactory.model.kafka;

import ir.maktabsharif.creational.abstractfactory.model.Notification;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class KafkaNotification implements Notification {
    private static final String TOPIC = "notification";
    private final String key;
    private final String value;

    @Override
    public String toString() {
        return "KafkaNotification{" +
               "topic='" + TOPIC + '\'' +
               ", key='" + key + '\'' +
               ", value='" + value + '\'' +
               '}';
    }
}
