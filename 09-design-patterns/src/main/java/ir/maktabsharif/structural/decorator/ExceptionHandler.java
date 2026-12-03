package ir.maktabsharif.structural.decorator;

public class ExceptionHandler implements Service {
    private final Service service;

    ExceptionHandler(Service service) {
        this.service = service;
    }

    @Override
    public void doSomething() {
        try {
            service.doSomething();
        } catch (Exception e) {
            IO.println("handle exception");
        }
    }
}
