public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Safari Park", "Casablanca");

        Animal a1 = new Animal("Feline", "Lion", 5, true);
        Animal a2 = new Animal("Feline", "Tigre", 4, true);
        Animal a3 = new Animal("Pachyderme", "Elephant", 10, true);
        Animal a4 = new Animal("Feline", "Lion", 6, true); // doublon

        Zoo zoo1 = new Zoo("Safari Park", "Casablanca");
        Zoo zoo2 = new Zoo("Belvedere", "Tunis");

// Ajouter des animaux
        zoo1.addAnimal(new Animal("Feline", "Lion", 5, true));
        zoo1.addAnimal(new Animal("Feline", "Tigre", 4, true));

        zoo2.addAnimal(new Animal("Pachyderme", "Elephant", 10, true));

// Comparer les deux zoos
        Zoo zooPlusPeuple = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Le zoo avec le plus d'animaux est : " + zooPlusPeuple.name +
                " avec " + zooPlusPeuple.count + " animaux.");


        // Affichage
        zoo.displayZoo();
        zoo.displayAnimals();

        // Suppression
        zoo.removeAnimal(a2); // supprime Tigre
        zoo.displayAnimals();

        // Vérification si plein
        System.out.println("Zoo plein ? " + zoo.isZooFull());

    }
}