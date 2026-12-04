package ir.maktabsharif.behavioral.chainofresponsibility.validator;


import java.util.Set;

public class Main {
    void main() {
        Min min = new Min(5);
        NotNull notNull = new NotNull();
        Max max = new Max(10);

        min.setNext(notNull);
        notNull.setNext(max);

        Set<String> errors = min.validate(null);
        IO.println(errors);
    }
}
