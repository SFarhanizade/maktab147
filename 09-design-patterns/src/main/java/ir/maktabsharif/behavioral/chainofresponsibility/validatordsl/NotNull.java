package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;


import java.util.Set;

public class NotNull extends BaseValidator {
    @Override
    public void validate(Integer request, Set<String> errors) {
        IO.println("inside notNull handler");
        if (request == null) {
            errors.add("must not be null");
        }
        super.validate(request, errors);
    }
}
