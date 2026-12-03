package ir.maktabsharif.creational.factorymethod;

import ir.maktabsharif.creational.factorymethod.model.JpaMessage;
import ir.maktabsharif.creational.factorymethod.model.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MessageJpaRepository implements MessageRepository {
    private final List<JpaMessage> table = new ArrayList<>();
    private final AtomicInteger id = new AtomicInteger(1);

    @Override
    public void save(Message message) {
        if (message instanceof JpaMessage jpaMessage) {
            jpaMessage.setId(id.getAndIncrement());
            table.add(jpaMessage);
        } else throw new IllegalStateException("message must be JpaMessage");
    }
}
