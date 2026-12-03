package ir.maktabsharif.creational.factorymethod.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@RequiredArgsConstructor
public class KafkaMessage implements Message {
    private final String topic;
    @Setter
    private String key;
    private final String value;

    @Override
    public String toString() {
        return "KafkaMessage{" +
               "topic='" + topic + '\'' +
               ", key='" + key + '\'' +
               ", value='" + value + '\'' +
               '}';
    }
}
