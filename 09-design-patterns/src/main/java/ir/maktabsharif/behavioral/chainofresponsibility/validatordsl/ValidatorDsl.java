package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ValidatorDsl {
    public static Validator buildValidator(String expression) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        String[] parts = expression.split("\\|");
        Validator validator = Validator.newInstance();
        for (var part : parts) {
            if (part.contains(" ")) {
                String[] details = part.split(" ");
                var methodName = details[0];
                var param = Integer.parseInt(details[1]);
                Method method = Validator.class.getDeclaredMethod(methodName, int.class);
                method.invoke(validator, param);
            } else {
                Method method = Validator.class.getDeclaredMethod(part);
                method.invoke(validator);
            }
        }
        return validator;
    }
}