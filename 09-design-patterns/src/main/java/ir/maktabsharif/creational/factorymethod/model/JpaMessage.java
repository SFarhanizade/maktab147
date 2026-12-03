package ir.maktabsharif.creational.factorymethod.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//jpa annotations
public class JpaMessage implements Message {
    //jpa annotations
    private Integer id;
    //jpa annotations
    private String message;

    public JpaMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "JpaMessage{" +
               "id=" + id +
               ", message='" + message + '\'' +
               '}';
    }
}
