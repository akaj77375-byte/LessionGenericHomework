package dao;

import dao.daoserviceimpl.GenericServiceDao;
import dataBase.Db;
import enums.Gender;
import model.Animal;
import model.Person;

import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AnimalServiceDao implements GenericServiceDao<Animal> {

    @Override
    public String add(List<Animal> t) {
        Db.animals.addAll(t);
        return "Успешно добавлен!";
    }

    @Override
    public Animal getById(Long id) {
        try {
            if (id==null||id.describeConstable().isEmpty()){
                throw new NullPointerException("Нельзя оставлять Id пустым!");
            }
            for (Animal a:Db.animals) {
                if (a.getId()==id){
                        return a;
                }
            }
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }catch (RuntimeException e){
            System.out.println("Ошибка поробуйте снова!");
        }

        return null;
    }

    @Override
    public List<Animal> getAll() {
        return Db.animals;
    }

    @Override
    public List<Animal> sortByName(int option) {
        if (option == 1) Db.animals.sort(Comparator.comparing(Animal::getName));
        else if (option == 2) Db.animals.sort(Comparator.comparing(Animal::getName).reversed());
        return Db.animals;
    }

    @Override
    public List<Animal> filterByGender(int option) {
        List<Animal> result = new ArrayList<>();
        Gender g = option == 1 ? Gender.FEMALE : Gender.MALE;
        for (Animal a : Db.animals) {
            if (a.getGender() == g) result.add(a);
        }
        return result;
    }



    @Override
    public List<Animal> clear() {
        Db.animals.clear();
        return Db.animals;
    }
}
