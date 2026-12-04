package ir.maktabsharif.behavioral.chainofresponsibility.simple;

public class HandlerA extends BaseHandler {
    @Override
    public void handle(Integer request) {
        IO.println("Inside Handler A");
        if (request > 0) {
            IO.println("is positive");
        }
        super.handle(request);
    }
}
