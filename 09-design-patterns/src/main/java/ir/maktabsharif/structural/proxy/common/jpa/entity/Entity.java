package ir.maktabsharif.structural.proxy.common.jpa.entity;

import java.util.List;

public interface Entity {
    Integer getId();

    void setId(Integer id);

    String getName();

    void setName(String name);

    List<ChildEntity> getChildren();

    void setChildren(List<ChildEntity> children);
}
