package ir.maktabsharif.sample;

import ir.maktabsharif.sample.operators.factory.OperationFactoryProviderImpl;

public class Main {
    static void main() {
        var factoryProvider = new OperationFactoryProviderImpl();
        var controller = new CalculatorController(factoryProvider);
        new WebServer(controller).run();
    }
}
