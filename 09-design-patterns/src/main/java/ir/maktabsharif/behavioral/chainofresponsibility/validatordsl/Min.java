package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;


import java.util.Set;

public class Min extends BaseValidator {
    private final int min;

    public Min(int min) {
        this.min = min;
    }

    @Override
    public void validate(Integer request, Set<String> errors) {
        IO.println("inside min handler");
        if (request == null || request < min) {
            errors.add("must be greater than " + min);
        }
        super.validate(request, errors);
    }
}
