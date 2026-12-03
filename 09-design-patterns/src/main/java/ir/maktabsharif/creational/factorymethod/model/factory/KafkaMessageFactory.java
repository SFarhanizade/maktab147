package ir.maktabsharif.creational.factorymethod.model.factory;

import ir.maktabsharif.creational.factorymethod.model.KafkaMessage;
import ir.maktabsharif.creational.factorymethod.model.Message;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class KafkaMessageFactory implements MessageFactory {
    private final String topic;

    @Override
    public Message createMessage(String message) {
        return new KafkaMessage(topic, message);
    }
}
