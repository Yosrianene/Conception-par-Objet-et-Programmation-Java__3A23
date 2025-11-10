package tn.esprit.gestionzoo.interfaces;

// Hérite des deux interfaces Carnivore et Herbivore
public interface Omnivore<T> extends Carnivore<T>, Herbivore<T> {
    void eatPlantAndMeat(T food);
}
