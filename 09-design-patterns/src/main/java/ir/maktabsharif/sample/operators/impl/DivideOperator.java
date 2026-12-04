package ir.maktabsharif.sample.operators.impl;

import ir.maktabsharif.sample.Calculator;
import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.operands.impl.DivideOperand;
import ir.maktabsharif.sample.operators.operands.Operand;

public class DivideOperator implements Operator {
    @Override
    public int operate(Operand operand) {
        var divideOperand = (DivideOperand) operand;
        return Calculator.divide(divideOperand.a(), divideOperand.b());
    }
}
