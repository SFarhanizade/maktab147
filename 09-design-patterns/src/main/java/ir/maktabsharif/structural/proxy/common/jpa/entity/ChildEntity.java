package ir.maktabsharif.structural.proxy.common.jpa.entity;

public class ChildEntity {
    private String name;

    public ChildEntity(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "ChildEntity{" +
               "name='" + name + '\'' +
               '}';
    }
}
