package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;


import java.util.Set;

public class Main {
    void main(String[] args) {
//        fluentApi();
        dsl();
//        domain specific language
    }

    void fluentApi() {
        Validator validator = Validator.newInstance()
                .notNull()
                .min(5)
                .max(10);

        Set<String> errors = validator.validate(null);

        IO.println(errors);
    }

    void dsl() {
        Validator validator = Validator.of("notNull|min 5|max 10");
        Set<String> errors = validator.validate(null);
        IO.println(errors);
    }
}
