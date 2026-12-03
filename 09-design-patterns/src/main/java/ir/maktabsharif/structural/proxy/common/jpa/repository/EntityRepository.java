package ir.maktabsharif.structural.proxy.common.jpa.repository;

import ir.maktabsharif.structural.proxy.common.jpa.entity.Entity;

public interface EntityRepository {
    Entity findById(int id);
}
