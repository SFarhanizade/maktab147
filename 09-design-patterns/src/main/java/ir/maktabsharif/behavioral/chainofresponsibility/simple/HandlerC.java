package ir.maktabsharif.behavioral.chainofresponsibility.simple;

public class HandlerC extends BaseHandler {
    @Override
    public void handle(Integer request) {
        IO.println("Inside Handler C");
        if (request % 5 == 0) {
            IO.println("can divided by 5");
        }
        super.handle(request);
    }
}
