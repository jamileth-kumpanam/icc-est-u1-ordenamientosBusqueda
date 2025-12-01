package controllers;

import models.Person;

public class SearchMethods {
      public boolean isSortedByAge(Person[] persons) {
        for (int i = 0; i < persons.length - 1; i++) {
            if (persons[i].getAge() > persons[i+1].getAge()) {
                return false;
            }
        }
        return true;
    }

    public boolean isSortedByName(Person[] persons) {
        for (int i = 0; i < persons.length - 1; i++) {
            if (persons[i].getName().compareToIgnoreCase(persons[i+1].getName()) > 0) {
                return false;
            }
        }
        return true;
    }

    public Person binarySearchByAge(Person[] persons, int age) {
        int left = 0, right = persons.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midAge = persons[mid].getAge();

            if (midAge == age) return persons[mid];
            if (midAge < age) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }

    public Person binarySearchByName(Person[] persons, String name) {
        int left = 0, right = persons.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            String midName = persons[mid].getName();

            int cmp = midName.compareToIgnoreCase(name);

            if (cmp == 0) return persons[mid];
            if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }
}