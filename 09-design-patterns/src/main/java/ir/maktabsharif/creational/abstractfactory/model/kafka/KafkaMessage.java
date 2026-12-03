package ir.maktabsharif.creational.abstractfactory.model.kafka;

import ir.maktabsharif.creational.abstractfactory.model.Message;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class KafkaMessage implements Message {
    private static final String TOPIC = "messages";
    private final String key;
    private final String value;

    @Override
    public String toString() {
        return "KafkaMessage{" +
               "topic='" + TOPIC + '\'' +
               ", key='" + key + '\'' +
               ", value='" + value + '\'' +
               '}';
    }
}
