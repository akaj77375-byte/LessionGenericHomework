package serviceImpl;

import dao.PersonServiceImplDao;
import dao.daoserviceimpl.GenericServiceDao;
import model.Person;
import service.GenericService;

import java.util.List;

public class PersonServiceImpl implements GenericService<Person> {
    GenericServiceDao<Person> dao=new PersonServiceImplDao();
    @Override
    public String add(List<Person> t) {
        return dao.add(t);
    }

    @Override
    public  Person getById(Long id) {
        return dao.getById(id);
    }

    @Override
    public List<Person> getAll() {
        return dao.getAll();
    }

    @Override
    public List<Person> sortByName(int option) {
        return dao.sortByName(option);
    }

    @Override
    public List<Person> filterByGender(int option) {
        return dao.filterByGender(option);
    }

    @Override
    public List<Person> clear() {
        return dao.clear();
    }
}
