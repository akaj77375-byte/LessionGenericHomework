import dao.PersonServiceImplDao;
import enums.Gender;
import model.Animal;
import model.Person;
import service.GenericService;
import serviceImpl.AnimalServiceImpl;
import serviceImpl.PersonServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GenericService<Person> personService=new PersonServiceImpl();
        GenericService<Animal>animalGenericService=new AnimalServiceImpl();
        boolean isTrue=true;
        while (isTrue) {
            System.out.println("""
                    1)Animal
                    2)Person
                    3)Exite
                    """);

            int vibor = sc.nextInt();
            switch (vibor) {

                    case 1 -> {
                        boolean isTrueA=true;
                        while (isTrueA) {
                        System.out.println("""
                                Действия с животными:
                                1) Добавить животное
                                2) Показать все животные
                                3) Найти по ID
                                4) Сортировка по имени
                                5) Фильтр по полу
                                6) Очистить список
                                7) Назад
                                """);
                        int animalChoice = sc.nextInt();
                        sc.nextLine();

                        switch (animalChoice) {
                            case 1 -> {
                                System.out.print("Введите ID: ");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.print("Введите имя: ");
                                String name = sc.nextLine();
                                System.out.print("Введите возраст: ");
                                int age = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Введите пол (1-FEMALE, 2-MALE): ");
                                int g = sc.nextInt();
                                sc.nextLine();
                                Gender gender = g == 1 ? Gender.FEMALE : Gender.MALE;
                                List<Animal> temp = new ArrayList<>();
                                temp.add(new Animal(id, name, age, gender));
                                System.out.println(animalGenericService.add(temp));
                            }
                            case 2 -> System.out.println(animalGenericService.getAll());
                            case 3 -> {
                                System.out.print("Введите ID: ");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(animalGenericService.getById(id));
                            }
                            case 4 -> {
                                System.out.print("1) По возрастанию 2) По убыванию: ");
                                int sortOption = sc.nextInt();
                                sc.nextLine();
                                System.out.println(animalGenericService.sortByName(sortOption));
                            }
                            case 5 -> {
                                System.out.print("1) FEMALE 2) MALE: ");
                                int filterOption = sc.nextInt();
                                sc.nextLine();
                                System.out.println(animalGenericService.filterByGender(filterOption));
                            }
                            case 6 -> {
                                animalGenericService.clear();
                                System.out.println("Список животных очищен!");
                            }
                            case 7 -> isTrueA=false;
                            default -> System.out.println("Неверный выбор!");
                        }
                    }
                }
                case 2 -> {
                    boolean isTrueP=true;
                    while (isTrueP) {
                        System.out.println("""
                                Действия с людьми:
                                1) Добавить человека
                                2) Показать всех
                                3) Найти по ID
                                4) Сортировка по имени
                                5) Фильтр по полу
                                6) Очистить список
                                7) Назад
                                """);
                        int personChoice = sc.nextInt();
                        sc.nextLine();

                        switch (personChoice) {
                            case 1 -> {
                                System.out.print("Введите ID: ");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.print("Введите имя: ");
                                String name = sc.nextLine();
                                System.out.print("Введите возраст: ");
                                int age = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Введите пол (1-FEMALE, 2-MALE): ");
                                int g = sc.nextInt();
                                sc.nextLine();
                                Gender gender = g == 1 ? Gender.FEMALE : Gender.MALE;
                                List<Person> temp = new ArrayList<>();
                                temp.add(new Person(id, name, age, gender));
                                System.out.println(personService.add(temp));
                            }
                            case 2 -> System.out.println(personService.getAll());
                            case 3 -> {
                                System.out.print("Введите ID: ");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(personService.getById(id));
                            }
                            case 4 -> {
                                System.out.print("1) По возрастанию 2) По убыванию: ");
                                int sortOption = sc.nextInt();
                                sc.nextLine();
                                System.out.println(personService.sortByName(sortOption));
                            }
                            case 5 -> {
                                System.out.print("1) FEMALE 2) MALE: ");
                                int filterOption = sc.nextInt();
                                sc.nextLine();
                                System.out.println(personService.filterByGender(filterOption));
                            }
                            case 6 -> {
                                personService.clear();
                                System.out.println("Список людей очищен!");
                            }
                            case 7 -> isTrueP = false;
                            default -> System.out.println("Неверный выбор!");
                        }
                    }
                }
                case 3 -> {
                    isTrue = false;
                    System.out.println("Выход из программы...");
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }


    }
