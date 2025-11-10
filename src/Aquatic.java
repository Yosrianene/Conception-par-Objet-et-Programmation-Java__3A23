package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.enums.Food;
import tn.esprit.gestionzoo.interfaces.Carnivore;

public abstract class Aquatic extends Animal implements Carnivore<Food> { // 🔹 Implémente Carnivore<Food>
    protected String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    // 🔹 Méthode abstraite : doit être redéfinie par toutes les classes filles
    public abstract void swim();

    public String getHabitat() {
        return habitat;
    }

    @Override
    public String toString() {
        return super.toString() + ", Habitat: " + habitat;
    }

    // 🔹 Instruction 31 : Redéfinition de equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aquatic)) return false;

        Aquatic other = (Aquatic) obj;
        return this.getName().equalsIgnoreCase(other.getName())
                && this.getAge() == other.getAge()
                && this.habitat.equalsIgnoreCase(other.getHabitat());
    }

    // 🔹 Instruction 37 : Implémentation de eatMeat() depuis Carnivore<Food>
    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH) {
            System.out.println("🐟 " + getName() + " mange de la viande.");
        } else {
            System.out.println("🚫 " + getName() + " ne mange pas de plantes !");
        }
    }
}
