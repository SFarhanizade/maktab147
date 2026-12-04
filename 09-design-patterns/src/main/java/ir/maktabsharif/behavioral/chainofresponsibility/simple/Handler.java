package ir.maktabsharif.behavioral.chainofresponsibility.simple;

public interface Handler {
    void setNext(Handler next);

    void handle(Integer request);
}
