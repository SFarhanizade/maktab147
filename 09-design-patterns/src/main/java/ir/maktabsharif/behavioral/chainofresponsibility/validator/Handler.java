package ir.maktabsharif.behavioral.chainofresponsibility.validator;

import java.util.Set;

public interface Handler {
    void setNext(BaseValidator next);

    Set<String> validate(Integer request);
}
