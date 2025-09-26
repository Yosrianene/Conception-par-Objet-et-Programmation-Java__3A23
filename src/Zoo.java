public class Zoo {
    String name;
    String city;
    Animal[] animals;
    int count;

    public static final int NBR_CAGES = 25;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.count = 0;
    }

    public void displayZoo() {
        System.out.println("Zoo: " + name + " situé à " + city);
        System.out.println("Capacité: " + NBR_CAGES + " cages");
        System.out.println("Animaux présents: " + count);
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("❌ Zoo plein, impossible d'ajouter " + animal.name);
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("⚠️ " + animal.name + " existe déjà !");
            return false;
        }
        animals[count++] = animal;
        System.out.println("✅ " + animal.name + " ajouté avec succès !");
        return true;
    }

    public void displayAnimals() {
        System.out.println("Animaux du zoo " + name + " :");
        for (int i = 0; i < count; i++) {
            System.out.println("- " + animals[i].name);
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < count; i++) {
            if (animals[i].name.equalsIgnoreCase(animal.name) &&
                    animals[i].family.equalsIgnoreCase(animal.family)) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println("❌ " + animal.name + " n'existe pas dans le zoo !");
            return false;
        }
        for (int i = index; i < count - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[count - 1] = null;
        count--;
        System.out.println("✅ " + animal.name + " a été supprimé du zoo.");
        return true;
    }

    public boolean isZooFull() {
        return count >= NBR_CAGES;
    }
    // Méthode statique : compare deux zoos et retourne celui avec le plus d'animaux
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.count >= z2.count) {
            return z1;
        } else {
            return z2;
        }
    }


    @Override
    public String toString() {
        return "Zoo [Name: " + name + ", City: " + city + ", Cages: " + NBR_CAGES + "]";
    }
}
