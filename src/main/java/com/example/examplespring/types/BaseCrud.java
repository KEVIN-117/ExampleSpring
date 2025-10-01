package com.example.examplespring.types;

public interface BaseCrud <T, ID>{
    T save(T entity);
    Iterable<T> findAll();
    void deleteById(ID id);
    T findById(ID id);
    T update(T entity, ID id);
}
