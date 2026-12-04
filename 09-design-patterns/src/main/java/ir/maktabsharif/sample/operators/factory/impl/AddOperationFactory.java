package ir.maktabsharif.sample.operators.factory.impl;

import ir.maktabsharif.sample.operators.impl.AddOperator;
import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.factory.OperationFactory;
import ir.maktabsharif.sample.operators.operands.impl.AddOperand;
import ir.maktabsharif.sample.operators.operands.Operand;

import java.util.Map;

public class AddOperationFactory implements OperationFactory {
    @Override
    public Operand createOperand(Map<String, String> params) {
        var a = Integer.parseInt(params.get("a"));
        var b = Integer.parseInt(params.get("b"));
        return new AddOperand(a, b);
    }

    @Override
    public Operator createOperator() {
        return new AddOperator();
    }
}
