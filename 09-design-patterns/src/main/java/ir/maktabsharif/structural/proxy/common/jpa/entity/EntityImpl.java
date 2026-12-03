package ir.maktabsharif.structural.proxy.common.jpa.entity;

import java.util.ArrayList;
import java.util.List;

public class EntityImpl implements Entity {
    private Integer id;
    private String name;
    private List<ChildEntity> children = new ArrayList<>();

    public EntityImpl(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public EntityImpl(Integer id, String name, List<ChildEntity> children) {
        this(id, name);
        this.children = children;
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public List<ChildEntity> getChildren() {
        return children;
    }

    @Override
    public void setChildren(List<ChildEntity> children) {
        this.children = children;
    }

    @Override
    public String toString() {
        return "Entity{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", children=" + children +
               '}';
    }
}
