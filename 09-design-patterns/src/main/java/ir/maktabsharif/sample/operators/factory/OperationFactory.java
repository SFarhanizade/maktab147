package ir.maktabsharif.sample.operators.factory;

import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.operands.Operand;

import java.util.Map;

public interface OperationFactory {

    Operand createOperand(Map<String, String> params);

    Operator createOperator();
}
