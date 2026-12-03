package ir.maktabsharif.creational.factorymethod.model.factory;

import ir.maktabsharif.creational.factorymethod.model.Message;

public interface MessageFactory {
    Message createMessage(String message);
}
