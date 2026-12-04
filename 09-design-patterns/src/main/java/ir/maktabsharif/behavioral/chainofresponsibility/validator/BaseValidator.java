package ir.maktabsharif.behavioral.chainofresponsibility.validator;


import java.util.HashSet;
import java.util.Set;

public abstract class BaseValidator implements Handler {
    private BaseValidator next;

    @Override
    public void setNext(BaseValidator next) {
        this.next = next;
    }

    @Override
    public Set<String> validate(Integer request) {
        IO.println("inside baseHandler");
        HashSet<String> errors = new HashSet<>();
        validate(request, errors);
        return errors;
    }

    public void validate(Integer request, Set<String> errors){
        if (next != null)
            next.validate(request, errors);
    }
}
