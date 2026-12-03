package ir.maktabsharif.creational.abstractfactory.model.jpa;

import ir.maktabsharif.creational.abstractfactory.model.Notification;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//jpa annotations
public class JpaNotification implements Notification {
    //jpa annotations
    private Integer id;
    //jpa annotations
    private String notification;

    public JpaNotification(String notification) {
        this.notification = notification;
    }

    @Override
    public String toString() {
        return "JpaNotification{" +
               "id=" + id +
               ", notification='" + notification + '\'' +
               '}';
    }
}
