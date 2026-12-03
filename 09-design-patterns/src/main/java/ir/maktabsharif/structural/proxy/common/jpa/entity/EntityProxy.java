package ir.maktabsharif.structural.proxy.common.jpa.entity;

import lombok.experimental.Delegate;

import java.util.List;

public class EntityProxy implements Entity {
    @Delegate
    private final Entity realEntity;

    public EntityProxy(Entity realEntity) {
        this.realEntity = realEntity;
    }

    @Override
    public String toString() {
        return "EntityProxy{" +
               "realEntity=" + realEntity +
               '}';
    }
}
