package dao.daoserviceimpl;

import model.Person;

import java.util.List;

public interface GenericServiceDao<T> {
    String add(List<T> t);
    T getById(Long id);
    List<T> getAll();
    List<T> sortByName(int option);
    List<T> filterByGender(int option);
    List<T> clear();
}
