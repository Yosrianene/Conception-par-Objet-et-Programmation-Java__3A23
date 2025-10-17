package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagement {
    public static void main(String[] args) {
        // Instanciation via les constructeurs par défaut (Instruction 21)
        Aquatic aquatic = new Aquatic();
        Dolphin dolphin = new Dolphin();
        Penguin penguin = new Penguin();

        // Instanciation via les constructeurs paramétrés (Instruction 22)
        Aquatic a1 = new Aquatic("Poisson", "Requin", 7, false, "Mer");
        Dolphin d1 = new Dolphin("Cétacé", "Dauphin", 10, true, "Océan", 35.5f);
        Penguin p1 = new Penguin("Oiseau", "Pingouin", 5, false, "Antarctique", 50.2f);

        // Affichage (Instruction 23)
        System.out.println(a1);
        System.out.println(d1);
        System.out.println(p1);

        // Appel de swim() (Instruction 24)
        System.out.println("\n--- Test de la méthode swim() ---");
        a1.swim();
        d1.swim();
        p1.swim();
    }
}
