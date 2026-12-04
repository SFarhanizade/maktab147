package ir.maktabsharif.behavioral.chainofresponsibility.simple;

public class HandlerB extends BaseHandler {
    @Override
    public void handle(Integer request) {
        IO.println("Inside Handler B");
        if (request % 2 == 0) {
            IO.println("is even");
        }
        super.handle(request);
    }
}
