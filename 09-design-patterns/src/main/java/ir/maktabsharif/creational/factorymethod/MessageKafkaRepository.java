package ir.maktabsharif.creational.factorymethod;

import ir.maktabsharif.creational.factorymethod.model.KafkaMessage;
import ir.maktabsharif.creational.factorymethod.model.Message;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public class MessageKafkaRepository implements MessageRepository {
    private final Map<String, Queue<KafkaMessage>> topics = new HashMap<>();
    private final AtomicLong key = new AtomicLong(1);

    @Override
    public void save(Message message) {
        if (message instanceof KafkaMessage kafkaMessage) {
            topics.compute(kafkaMessage.getTopic(), (_, topic) -> {
                if (topic == null) {
                    topic = new LinkedList<>();
                }
                kafkaMessage.setKey("key-" + key.getAndIncrement());
                topic.add(kafkaMessage);
                return topic;
            });
        } else throw new IllegalStateException("message must be KafkaMessage");
    }
}
