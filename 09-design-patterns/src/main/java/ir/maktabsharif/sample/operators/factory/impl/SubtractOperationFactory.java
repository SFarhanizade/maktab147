package ir.maktabsharif.sample.operators.factory.impl;

import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.impl.SubtractOperator;
import ir.maktabsharif.sample.operators.factory.OperationFactory;
import ir.maktabsharif.sample.operators.operands.Operand;
import ir.maktabsharif.sample.operators.operands.impl.SubtractOperand;

import java.util.Map;

public class SubtractOperationFactory implements OperationFactory {
    @Override
    public Operand createOperand(Map<String, String> params) {
        var a = Integer.parseInt(params.get("a"));
        var b = Integer.parseInt(params.get("b"));
        return new SubtractOperand(a, b);
    }

    @Override
    public Operator createOperator() {
        return new SubtractOperator();
    }
}
