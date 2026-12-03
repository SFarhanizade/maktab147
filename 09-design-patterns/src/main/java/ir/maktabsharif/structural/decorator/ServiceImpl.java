package ir.maktabsharif.structural.decorator;

public class ServiceImpl implements Service {

    public void doSomething() {
        IO.println("real service");
        throw new RuntimeException();
    }
}
