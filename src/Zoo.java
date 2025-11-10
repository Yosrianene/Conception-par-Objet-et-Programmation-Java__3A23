package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.exceptions.InvalidAgeException;
import tn.esprit.gestionzoo.exceptions.ZooFullException;

public class Zoo {
    private String name;
    private String city;
    private Animal[] animals;
    private int count;

    public static final int NBR_CAGES = 3; // 🔹 Réduit à 3 pour le test Prosit 7

    // 🔹 Constructeur
    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.count = 0;
    }

    // 🔹 Instruction 32 : méthode modifiée pour lever des exceptions
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {
        // Vérifie l'âge de l'animal
        if (animal.getAge() < 0) {
            throw new InvalidAgeException("L'âge de l'animal " + animal.getName() + " est invalide !");
        }

        // Vérifie si le zoo est plein
        if (count >= NBR_CAGES) {
            throw new ZooFullException("Le zoo est plein ! Impossible d’ajouter " + animal.getName());
        }

        // Ajout de l'animal
        animals[count++] = animal;
        System.out.println("✅ " + animal.getName() + " ajouté avec succès ! (" + count + "/" + NBR_CAGES + ")");
    }

    // 🔹 Affiche tous les animaux du zoo
    public void displayAnimals() {
        if (count == 0) {
            System.out.println("Aucun animal dans le zoo.");
            return;
        }

        System.out.println("\nAnimaux du zoo " + name + " à " + city + " :");
        for (int i = 0; i < count; i++) {
            System.out.println("- " + animals[i].getName());
        }
    }

    // 🔹 Getters
    public String getName() { return name; }
    public String getCity() { return city; }
    public int getCount() { return count; }
}
