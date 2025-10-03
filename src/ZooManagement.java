package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Belvedere", "Tunis");

        Animal a1 = new Animal("Felin", "Lion", 5, true);
        Animal a2 = new Animal("Felin", "Tigre", 4, true);

        zoo.addAnimal(a1);
        zoo.addAnimal(a2);

        zoo.displayAnimals();
    }
}
