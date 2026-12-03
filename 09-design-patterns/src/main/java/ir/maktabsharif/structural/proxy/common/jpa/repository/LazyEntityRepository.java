package ir.maktabsharif.structural.proxy.common.jpa.repository;

import ir.maktabsharif.structural.proxy.common.jpa.entity.ChildEntity;
import ir.maktabsharif.structural.proxy.common.jpa.entity.Entity;
import ir.maktabsharif.structural.proxy.common.jpa.entity.EntityExtendProxy;
import ir.maktabsharif.structural.proxy.common.jpa.entity.EntityProxy;

import java.util.List;

public class LazyEntityRepository implements EntityRepository {
    @Override
    public Entity findById(int id) {
        return new EntityProxy(new EntityExtendProxy(id, "name", () -> {
            try {
                Thread.sleep(2_000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return List.of(new ChildEntity("child"));
        }));
    }
}
