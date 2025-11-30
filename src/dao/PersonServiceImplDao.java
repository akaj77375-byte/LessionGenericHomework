package dao;

import dao.daoserviceimpl.GenericServiceDao;
import dataBase.Db;
import enums.Gender;
import model.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PersonServiceImplDao implements GenericServiceDao<Person> {

    @Override
    public String add(List<Person> t) {
        Db.people.addAll(t);
        return "Успешно сохранино!";
    }

    @Override
    public Person getById(Long id) {
        try {
            if (id==null||id.describeConstable().isEmpty()){
                throw new NullPointerException("Нельзя оставлять Id пустым!");
            }
            for (Person p:Db.people) {
                if (p.getId()==id){
                    return p;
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
    public List<Person> getAll() {
        return Db.people;
    }


        @Override
        public List<Person> sortByName(int option) {
            if (option == 1) Db.people.sort(Comparator.comparing(Person::getName));
            else if (option == 2) Db.people.sort(Comparator.comparing(Person::getName).reversed());
            return Db.people;
        }

    @Override
        public List<Person> filterByGender(int option) {
            List<Person> result = new ArrayList<>();
            Gender g = option == 1 ? Gender.FEMALE : Gender.MALE;
            for (Person p : Db.people) {
                if (p.getGender() == g) result.add(p);
            }
            return result;
        }

    @Override
    public List<Person> clear() {
        Db.people.clear();
        return Db.people;
    }
}

