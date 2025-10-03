package tn.esprit.gestionzoo.entities;

public class Zoo {
    private String name;
    private String city;
    private Animal[] animals;
    private int count;

    public static final int NBR_CAGES = 25;

    // Constructeur
    public Zoo(String name, String city) {
        setName(name); // validation via setter
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.count = 0;
    }

    // Getter & Setter pour name
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("⚠️ Le nom du zoo ne doit pas être vide. Valeur par défaut = 'Zoo'.");
            this.name = "Zoo";
        } else {
            this.name = name;
        }
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    // Vérifie si le zoo est plein
    public boolean isZooFull() {
        return count >= NBR_CAGES;
    }

    // Ajouter un animal
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("❌ Zoo plein, impossible d'ajouter " + animal.getName());
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("⚠️ " + animal.getName() + " existe déjà !");
            return false;
        }
        animals[count++] = animal;
        System.out.println("✅ " + animal.getName() + " ajouté avec succès !");
        return true;
    }

    // Affiche les animaux
    public void displayAnimals() {
        System.out.println("Animaux du zoo " + name + " :");
        for (int i = 0; i < count; i++) {
            System.out.println("- " + animals[i].getName());
        }
    }

    // Recherche un animal
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < count; i++) {
            if (animals[i].getName().equalsIgnoreCase(animal.getName()) &&
                    animals[i].getFamily().equalsIgnoreCase(animal.getFamily())) {
                return i;
            }
        }
        return -1;
    }

    // Supprimer un animal
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println("❌ " + animal.getName() + " n'existe pas dans le zoo !");
            return false;
        }
        for (int i = index; i < count - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[count - 1] = null;
        count--;
        System.out.println("✅ " + animal.getName() + " a été supprimé du zoo.");
        return true;
    }

    // Comparer deux zoos
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.count >= z2.count) ? z1 : z2;
    }

    @Override
    public String toString() {
        return "Zoo [Name: " + name + ", City: " + city + ", Cages: " + NBR_CAGES + "]";
    }
}
