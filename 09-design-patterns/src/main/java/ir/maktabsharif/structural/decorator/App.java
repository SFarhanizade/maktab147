package ir.maktabsharif.structural.decorator;

public class App {
    void main() {
        Service service = new LoggedService(
                new ExceptionHandler(
                        new ServiceImpl()
                )
        );

        runService(service);
    }

    void runService(Service service) {
        service.doSomething();
    }
}
