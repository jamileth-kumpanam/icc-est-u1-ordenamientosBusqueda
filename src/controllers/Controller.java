package controllers;

import models.Person;
import views.View;

public class Controller {

    private View view;
    private SortingMethods sorter;
    private SearchMethods searcher;
    private Person[] persons = new Person[0];

    public Controller(View view, SortingMethods sorter, SearchMethods searcher) {
        this.view = view;
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public void start() {
        int option;
        do {
            option = view.showMenu();

            switch (option) {
                case 1 -> inputPersons();
                case 2 -> addPersons();
                case 3 -> sortPersons();
                case 4 -> searchPerson();
                case 5 -> view.displayPersons(persons);
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (option != 6);
    }

    public void inputPersons() {
        System.out.println("¿Cuántas personas deseas ingresar?");
        int n = new java.util.Scanner(System.in).nextInt();

        persons = new Person[n];
        for (int i = 0; i < n; i++) {
            persons[i] = view.inputPerson();
        }
    }

    public void addPersons() {
        Person newPerson = view.inputPerson();

        Person[] newArray = new Person[persons.length + 1];
        System.arraycopy(persons, 0, newArray, 0, persons.length);
        newArray[persons.length] = newPerson;

        persons = newArray;
    }

    public void sortPersons() {
        int method = view.selectSortingMethod();

        switch (method) {
            case 1 -> sorter.sortByNameWithBubble(persons);
            case 2 -> sorter.sortByNameWithSelectionDes(persons);
            case 3 -> sorter.sortByAgeWithInsertion(persons);
            case 4 -> sorter.sortByNameWithInsertion(persons);
            default -> System.out.println("Método inválido.");
        }
    }

    public void searchPerson() {
        if (persons.length == 0) {
            System.out.println("No hay personas registradas.");
            return;
        }

        int option = view.selectSearchCriterion();

        if (option == 1) {
            if (!searcher.isSortedByAge(persons)) {
                System.out.println("Arreglo no ordenado por edad. Ordenando primero...");
                sorter.sortByAgeWithInsertion(persons);
            }

            int age = view.inputAge();
            Person result = searcher.binarySearchByAge(persons, age);
            view.displaySearchResult(result);

        } else if (option == 2) {
            if (!searcher.isSortedByName(persons)) {
                System.out.println("Arreglo no ordenado por nombre. Ordenando primero...");
                sorter.sortByNameWithInsertion(persons);
            }

            String name = view.inputName();
            Person result = searcher.binarySearchByName(persons, name);
            view.displaySearchResult(result);
        }
    }
}