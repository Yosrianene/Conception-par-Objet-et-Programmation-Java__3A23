package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Belvedere", "Tunis");

        Dolphin d1 = new Dolphin("Delphinidae", "Flipper", 8, true, "Océan", 25.5f);
        Penguin p1 = new Penguin("Spheniscidae", "Pingu", 4, false, "Arctique", 15.2f);
        Penguin p2 = new Penguin("Spheniscidae", "Tux", 6, false, "Antarctique", 22.8f);

        // Ajout
        zoo.addAquaticAnimal(d1);
        zoo.addAquaticAnimal(p1);
        zoo.addAquaticAnimal(p2);

        System.out.println("\n--- Test de swim() ---");
        zoo.showAllAquaticSwims();

        System.out.println("\n--- Profondeur maximale des pingouins ---");
        System.out.println("🧭 " + zoo.maxPenguinSwimmingDepth() + " mètres");

        System.out.println("\n--- Nombre d’animaux aquatiques par type ---");
        zoo.displayNumberOfAquaticsByType();
    }
}
