package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;


import java.util.Set;

public class Max extends BaseValidator {
    private final int max;

    public Max(int max) {
        this.max = max;
    }

    @Override
    public void validate(Integer request, Set<String> errors) {
        IO.println("inside max handler");
        if (request == null || request > max) {
            errors.add("must be smaller than " + max);
        }
        super.validate(request, errors);
    }
}
