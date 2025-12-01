package views;

import java.util.Scanner;

import models.Person;

public class View {
    private Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Ingresar personas");
        System.out.println("2. Agregar una persona");
        System.out.println("3. Ordenar");
        System.out.println("4. Buscar persona");
        System.out.println("5. Mostrar personas");
        System.out.println("6. Salir");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public Person inputPerson() {
        sc.nextLine();
        System.out.print("Ingresa nombre: ");
        String name = sc.nextLine();

        System.out.print("Ingresa edad: ");
        int age = sc.nextInt();

        return new Person(name, age);
    }

    public int selectSortingMethod() {
        System.out.println("\n--- MÉTODOS DE ORDENAMIENTO ---");
        System.out.println("1. Nombre con Burbuja");
        System.out.println("2. Nombre con Selección Desc");
        System.out.println("3. Edad con Inserción");
        System.out.println("4. Nombre con Inserción");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public int selectSearchCriterion() {
        System.out.println("\n--- CRITERIO DE BÚSQUEDA ---");
        System.out.println("1. Buscar por edad");
        System.out.println("2. Buscar por nombre");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public void displayPersons(Person[] persons) {
        System.out.println("\n--- LISTA DE PERSONAS ---");
        if (persons.length == 0) {
            System.out.println("No hay personas ingresadas.");
            return;
        }

        for (Person p : persons) {
            System.out.println(p);
        }
    }

    public void displaySearchResult(Person p) {
        if (p == null) {
            System.out.println("Persona no encontrada.");
        } else {
            System.out.println("Persona encontrada: " + p);
        }
    }

    public int inputAge() {
        System.out.print("Ingresa la edad a buscar: ");
        return sc.nextInt();
    }

    public String inputName() {
        sc.nextLine();
        System.out.print("Ingresa el nombre a buscar: ");
        return sc.nextLine();
    }
}