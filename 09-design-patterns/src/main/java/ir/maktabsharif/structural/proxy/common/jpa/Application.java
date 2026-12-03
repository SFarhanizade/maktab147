package ir.maktabsharif.structural.proxy.common.jpa;

import ir.maktabsharif.structural.proxy.common.jpa.repository.EagerEntityRepository;
import ir.maktabsharif.structural.proxy.common.jpa.repository.EntityRepository;
import ir.maktabsharif.structural.proxy.common.jpa.repository.LazyEntityRepository;

public class Application {
    void main() {
        String mode = "lazy";
        EntityRepository repository = switch (mode) {
            case "eager" -> new EagerEntityRepository();
            case "lazy" -> new LazyEntityRepository();
            default -> throw new IllegalStateException("Unsupported mode: " + mode);
        };
        EntityService service = new EntityService(repository);
        service.loadEntity(1);
    }
}
