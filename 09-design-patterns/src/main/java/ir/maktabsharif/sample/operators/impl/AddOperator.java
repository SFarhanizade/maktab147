package ir.maktabsharif.sample.operators.impl;

import ir.maktabsharif.sample.Calculator;
import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.operands.impl.AddOperand;
import ir.maktabsharif.sample.operators.operands.Operand;

public class AddOperator implements Operator {
    @Override
    public int operate(Operand operand) {
        var addOperand = (AddOperand) operand;
        return Calculator.add(addOperand.a(), addOperand.b());
    }
}
