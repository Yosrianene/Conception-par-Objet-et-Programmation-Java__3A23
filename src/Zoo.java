package tn.esprit.gestionzoo.entities;

public class Zoo {
    private String name;
    private String city;
    private Animal[] animals;
    private Aquatic[] aquaticAnimals; // 🔹 Instruction 25
    private int count;
    private int aquaticCount;

    public static final int NBR_CAGES = 25;
    public static final int MAX_AQUATICS = 10;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.aquaticAnimals = new Aquatic[MAX_AQUATICS];
        this.count = 0;
        this.aquaticCount = 0;
    }

    // 🔹 Ajouter un animal terrestre
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("❌ Le zoo est plein, impossible d’ajouter " + animal.getName());
            return false;
        }
        animals[count++] = animal;
        System.out.println("✅ " + animal.getName() + " ajouté au zoo !");
        return true;
    }

    // 🔹 Instruction 26 : Ajouter un animal aquatique
    public void addAquaticAnimal(Aquatic aquatic) {
        if (aquaticCount >= MAX_AQUATICS) {
            System.out.println("❌ Impossible d'ajouter plus d'animaux aquatiques !");
            return;
        }
        aquaticAnimals[aquaticCount++] = aquatic;
        System.out.println("✅ " + aquatic.getName() + " ajouté parmi les animaux aquatiques !");
    }

    // 🔹 Instruction 27 : afficher swim() de tous les aquatiques
    public void showAllAquaticSwims() {
        if (aquaticCount == 0) {
            System.out.println("Aucun animal aquatique à afficher.");
            return;
        }
        for (int i = 0; i < aquaticCount; i++) {
            aquaticAnimals[i].swim();
        }
    }

    // 🔹 Instruction 29 : profondeur max des pingouins
    public float maxPenguinSwimmingDepth() {
        float max = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                float depth = ((Penguin) aquaticAnimals[i]).getSwimmingDepth();
                if (depth > max) max = depth;
            }
        }
        return max;
    }

    // 🔹 Instruction 30 : nombre de dauphins et pingouins
    public void displayNumberOfAquaticsByType() {
        int dolphinCount = 0, penguinCount = 0;

        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) dolphinCount++;
            else if (aquaticAnimals[i] instanceof Penguin) penguinCount++;
        }

        System.out.println("🐬 Nombre de dauphins : " + dolphinCount);
        System.out.println("🐧 Nombre de pingouins : " + penguinCount);
    }

    // Vérifie si le zoo est plein
    public boolean isZooFull() {
        return count >= NBR_CAGES;
    }

    @Override
    public String toString() {
        return "Zoo [Nom: " + name + ", Ville: " + city +
                ", Animaux terrestres: " + count +
                ", Animaux aquatiques: " + aquaticCount + "]";
    }
}
