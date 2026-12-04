package ir.maktabsharif.sample.operators.factory;

import ir.maktabsharif.sample.operators.factory.impl.AddOperationFactory;
import ir.maktabsharif.sample.operators.factory.impl.DividerOperationFactory;
import ir.maktabsharif.sample.operators.factory.impl.MultiplyOperationFactory;
import ir.maktabsharif.sample.operators.factory.impl.SubtractOperationFactory;

public class OperationFactoryProviderImpl implements OperationFactoryProvider {
    @Override
    public OperationFactory get(String operation) {
        return switch (operation) {
            case "add" -> new AddOperationFactory();
            case "sub" -> new SubtractOperationFactory();
            case "mul" -> new MultiplyOperationFactory();
            case "div" -> new DividerOperationFactory();
            default -> throw new IllegalStateException();
        };
    }
}
