package ir.maktabsharif.structural.proxy.common.transaction;

public class DbApp {
    void main() {
        Repository repository = new TransactionalRepository();
        repository.save("");
    }
}