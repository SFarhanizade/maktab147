package ir.maktabsharif.structural.decorator;

public class LoggedService implements Service {
    private final Service service;

    LoggedService(Service service) {
        this.service = service;
    }

    @Override
    public void doSomething() {
        IO.println("log before");
        service.doSomething();
        IO.println("log after");
    }
}
