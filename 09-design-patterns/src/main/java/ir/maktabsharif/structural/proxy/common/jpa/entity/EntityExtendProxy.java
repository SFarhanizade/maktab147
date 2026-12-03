package ir.maktabsharif.structural.proxy.common.jpa.entity;

import java.util.List;
import java.util.function.Supplier;

public class EntityExtendProxy extends EntityImpl {
    private Supplier<List<ChildEntity>> childrenSupplier;
    private boolean loaded = false;

    public EntityExtendProxy(Integer id, String name, Supplier<List<ChildEntity>> childrenSupplier) {
        super(id, name);
        this.childrenSupplier = childrenSupplier;
    }

    @Override
    public List<ChildEntity> getChildren() {
        if (!loaded) {
            IO.println("Load children");
            setChildren(childrenSupplier.get());
            loaded = true;
        }
        return super.getChildren();
    }
}
