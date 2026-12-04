package ir.maktabsharif.behavioral.chainofresponsibility.simple;

public class BaseHandler implements Handler {
    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(Integer request) {
        if (next != null)
            next.handle(request);
        //else end
    }
}
