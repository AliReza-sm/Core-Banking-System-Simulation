package service;

import domains.BaseEntity;
import lombok.RequiredArgsConstructor;
import repository.CrudRepository;

import java.util.List;

@RequiredArgsConstructor
public class BaseServiceImpl <
        T extends BaseEntity<ID>, ID, R extends CrudRepository<T, ID>>
        implements BaseService<T, ID>{

    protected final R repository;

    @Override
    public T create(T t) {
        return repository.create(t);
    }

    @Override
    public boolean update(T t) {
        return repository.update(t);
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public T findById(ID id) {
        return repository.findById(id);
    }

    @Override
    public int deleteById(ID id) {
        return repository.deleteById(id);
    }

    @Override
    public int deleteAll() {
        return repository.deleteAll();
    }

    @Override
    public boolean existsById(ID id) {
        return repository.existsById(id);
    }

    @Override
    public long countAll() {
        return repository.countAll();
    }
}
