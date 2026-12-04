package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;

import lombok.SneakyThrows;

import java.util.Set;

public class Validator {

    private Handler firstHandler = new EmptyHandler();
    private Handler lastHandler = firstHandler;

    public static Validator newInstance() {
        return new Validator();
    }

    @SneakyThrows
    public static Validator of(String expression) {
        return ValidatorDsl.buildValidator(expression);
    }

    public Validator notNull() {
        checkDuplicate(NotNull.class);
        setNext(new NotNull());
        return this;
    }

    private void setNext(Handler notNull) {
        lastHandler.setNext(notNull);
        lastHandler = notNull;
    }

    private void checkDuplicate(Class<? extends Handler> handler) {
        if (handler.isInstance(lastHandler))
            throw new IllegalStateException("%s is already set.".formatted(handler.getSimpleName()));
    }

    public Validator min(int minValue) {
        checkDuplicate(Min.class);
        setNext(new Min(minValue));
        return this;
    }

    public Validator max(int maxValue) {
        checkDuplicate(Max.class);
        setNext(new Max(maxValue));
        return this;
    }

    public Set<String> validate(Integer value) {
        return firstHandler.validate(value);
    }
}
