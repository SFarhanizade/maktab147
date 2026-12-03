package ir.maktabsharif.structural.proxy.common.jpa.repository;

import ir.maktabsharif.structural.proxy.common.jpa.entity.ChildEntity;
import ir.maktabsharif.structural.proxy.common.jpa.entity.Entity;
import ir.maktabsharif.structural.proxy.common.jpa.entity.EntityImpl;

import java.util.List;

public class EagerEntityRepository implements EntityRepository {
    @Override
    public Entity findById(int id) {
        try {
            Thread.sleep(2_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return new EntityImpl(id, "name", List.of(new ChildEntity("child")));
    }
}
