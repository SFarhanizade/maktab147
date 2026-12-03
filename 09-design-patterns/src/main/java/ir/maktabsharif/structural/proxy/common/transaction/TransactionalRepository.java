package ir.maktabsharif.structural.proxy.common.transaction;

public class TransactionalRepository extends Repository {
    @Override
    public void save(Object entity) {//AOP
        IO.println("open transaction");
        super.save(entity);
        IO.println("close transaction");
    }
}