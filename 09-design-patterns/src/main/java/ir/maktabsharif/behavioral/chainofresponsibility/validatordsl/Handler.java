package ir.maktabsharif.behavioral.chainofresponsibility.validatordsl;

import java.util.Set;

public interface Handler {
    void setNext(Handler next);

    Set<String> validate(Integer request);
}
