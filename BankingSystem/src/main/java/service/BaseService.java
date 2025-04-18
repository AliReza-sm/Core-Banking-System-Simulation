package service;

import domains.BaseEntity;

import java.io.Serializable;
import java.util.List;

public interface BaseService<T extends BaseEntity<ID>, ID> {
    T create(T t);

    boolean update(T t);

    List<T> findAll();

    T findById(ID id);

    int deleteById(ID id);

    int deleteAll();

    boolean existsById(ID id);

    long countAll();
}
