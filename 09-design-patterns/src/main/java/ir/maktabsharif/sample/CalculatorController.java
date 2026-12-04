package ir.maktabsharif.sample;

import ir.maktab.webserver.HttpRequest;
import ir.maktabsharif.sample.operators.Operator;
import ir.maktabsharif.sample.operators.factory.OperationFactory;
import ir.maktabsharif.sample.operators.factory.OperationFactoryProvider;
import ir.maktabsharif.sample.operators.operands.Operand;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
public class CalculatorController {
    private final OperationFactoryProvider factoryProvider;

    public Object process(HttpRequest request) {
        var params = getParams(request);
        var operation = params.get("operation");

        OperationFactory factory = factoryProvider.get(operation);
        Operand operand=factory.createOperand(params);
        Operator operator=factory.createOperator();

        return operator.operate(operand);

    }

    private static Map<String, String> getParams(HttpRequest request) {
        Map<String, String> params = new HashMap<>();

        var parts = request.getUri()
                .split("\\?")[1]
                .split("&");
        for (var part : parts) {
            var pair = part.split("=");
            params.put(pair[0], pair[1]);
        }
        return params;
    }

    public int add(int a, int b) {
        return Calculator.add(a, b);
    }
}
