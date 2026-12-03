package ir.maktabsharif.structural.proxy.common.jpa;

import ir.maktabsharif.structural.proxy.common.jpa.entity.ChildEntity;
import ir.maktabsharif.structural.proxy.common.jpa.entity.Entity;
import ir.maktabsharif.structural.proxy.common.jpa.repository.EntityRepository;

import java.util.List;

public class EntityService {
    private final EntityRepository repository;

    public EntityService(EntityRepository repository) {
        this.repository = repository;
    }

    public void loadEntity(int id) {
        IO.println("Load entity");
        Entity entity = repository.findById(id);
        IO.println(entity);
        IO.println("Get children");
        List<ChildEntity> children = entity.getChildren();
        IO.println(children);
        children = entity.getChildren();
        IO.println(children);
        IO.println(entity);
    }
}
