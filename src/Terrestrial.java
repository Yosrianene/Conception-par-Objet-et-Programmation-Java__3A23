package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.enums.Food;
import tn.esprit.gestionzoo.interfaces.Omnivore;

public class Terrestrial extends Animal implements Omnivore<Food> {
    private int nbrLegs;

    // 🔹 Constructeur
    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    @Override
    public String toString() {
        return super.toString() + ", Nombre de pattes: " + nbrLegs;
    }

    // 🔹 Implémentation des méthodes de Omnivore<Food>
    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH) {
            System.out.println("🦁 " + getName() + " mange de la viande.");
        } else {
            System.out.println("🚫 " + getName() + " ne mange pas que des plantes !");
        }
    }

    @Override
    public void eatPlant(Food plant) {
        if (plant == Food.PLANT || plant == Food.BOTH) {
            System.out.println("🌿 " + getName() + " mange des plantes.");
        } else {
            System.out.println("🚫 " + getName() + " ne mange pas que de la viande !");
        }
    }

    @Override
    public void eatPlantAndMeat(Food food) {
        if (food == Food.BOTH) {
            System.out.println("🍽️ " + getName() + " mange à la fois viande et plantes.");
        } else {
            System.out.println("⚠️ " + getName() + " est omnivore, il mange les deux !");
        }
    }
}
