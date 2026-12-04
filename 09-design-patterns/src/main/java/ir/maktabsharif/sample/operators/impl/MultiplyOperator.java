package ir.maktabsharif.sample.operators.impl;

import ir.maktabsharif.sample.Calculator;
import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.operands.impl.MultiplyOperand;
import ir.maktabsharif.sample.operators.operands.Operand;

public class MultiplyOperator implements Operator {
    @Override
    public int operate(Operand operand) {
        var multiplyOperand = (MultiplyOperand) operand;
        return Calculator.multiply(multiplyOperand.a(), multiplyOperand.b());
    }
}
