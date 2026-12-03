package ir.maktabsharif.creational.factorymethod.model.factory;

import ir.maktabsharif.creational.factorymethod.model.JpaMessage;
import ir.maktabsharif.creational.factorymethod.model.Message;

public class JpaMessageFactory implements MessageFactory {
    @Override
    public Message createMessage(String message) {
        return new JpaMessage("JPA: " + message);
    }
}
