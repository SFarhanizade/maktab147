package ir.maktabsharif.creational.factorymethod;

import ir.maktabsharif.creational.factorymethod.model.Message;

public interface MessageRepository {
    void save(Message message);
}
