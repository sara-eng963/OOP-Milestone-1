package dao;

public interface Dao<T> {


    T add(T entity);

    T getById(int id);

    T update(T entity);

    boolean delete(int id);
}