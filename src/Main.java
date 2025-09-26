public class Main {
    public static void main(String[] args) {
        Animal lion = new Animal("Felidae", "Lion", 5, true);

        // Zoo avec 2 paramètres seulement
        Zoo myZoo = new Zoo("Safari Park", "Casablanca");

        // Ajouter l’animal
        myZoo.addAnimal(lion);

        System.out.println("\n--- Affichage avec displayZoo() ---");
        myZoo.displayZoo();

        System.out.println("\n--- Affichage direct du zoo et de l’animal ---");
        System.out.println(myZoo);            // utilise toString() du zoo
        System.out.println(myZoo.animals[0]); // utilise toString() de l'animal
    }
}
