package repository;

import domains.BaseEntity;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T extends BaseEntity<ID>, ID> {
    T create(T t);

    boolean update(T t);

    List<T> findAll();

    T findById(ID id);

    int deleteById(ID id);

    int deleteAll();

    boolean existsById(ID id);

    long countAll();
}
