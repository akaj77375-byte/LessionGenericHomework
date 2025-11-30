package serviceImpl;

import dao.AnimalServiceDao;
import dao.daoserviceimpl.GenericServiceDao;
import model.Animal;
import service.GenericService;

import java.util.List;

public class AnimalServiceImpl implements GenericService<Animal> {
  private final GenericServiceDao<Animal> dao = new AnimalServiceDao();


    @Override
    public String add(List<Animal> t) {

        return dao.add(t);
    }

    @Override
    public Animal getById(Long id) {

        return  dao.getById(id);
    }

    @Override
    public List<Animal> getAll() {

        return dao.getAll();
    }

    @Override
    public List<Animal> sortByName(int option) {
        return dao.sortByName(option);
    }

    @Override
    public List<Animal> filterByGender(int option) {
        return dao.filterByGender(option);
    }

    @Override
    public List<Animal> clear() {
        return dao.clear();
    }
}
