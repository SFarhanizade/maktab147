package ir.maktabsharif.behavioral.chainofresponsibility.simple;

public class Main {
    void main() {
        HandlerA a = new HandlerA();
        HandlerB b = new HandlerB();
        HandlerC c = new HandlerC();
        a.setNext(b);
        b.setNext(c);

        Integer request = 15;
        a.handle(request);
    }
}
