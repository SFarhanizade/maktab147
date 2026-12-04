package ir.maktabsharif.sample.operators.impl;

import ir.maktabsharif.sample.Calculator;
import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.operands.Operand;
import ir.maktabsharif.sample.operators.operands.impl.SubtractOperand;

public class SubtractOperator implements Operator {
    @Override
    public int operate(Operand operand) {
        var subtractOperand = (SubtractOperand) operand;
        return Calculator.subtract(subtractOperand.a(), subtractOperand.b());
    }
}
