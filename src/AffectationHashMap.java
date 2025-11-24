import java.util.*;

public class AffectationHashMap {
    private HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }

    // Instruction 2: Ajouter un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (!affectations.containsKey(e)) {
            affectations.put(e, d);
            // Augmenter le nombre d'employés dans le département
            d.setNombreEmployes(d.getNombreEmployes() + 1);
            System.out.println("Employé " + e.getNom() + " affecté au département " + d.getNom());
        } else {
            System.out.println("L'employé " + e.getNom() + " est déjà affecté à un département");
        }
    }

    // Instruction 3: Afficher tous les employés et leurs départements
    public void afficherEmployesEtDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation enregistrée");
            return;
        }

        System.out.println("=== Liste des affectations ===");
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            Employe e = entry.getKey();
            Departement d = entry.getValue();
            System.out.println("Employé: " + e.getNom() + " " + e.getPrenom() +
                    " | Département: " + d.getNom() +
                    " (ID: " + d.getId() + ")");
        }
    }

    // Instruction 4: Supprimer un employé
    public void supprimerEmploye(Employe e) {
        Departement d = affectations.remove(e);
        if (d != null) {
            // Diminuer le nombre d'employés dans le département
            d.setNombreEmployes(d.getNombreEmployes() - 1);
            System.out.println("Employé " + e.getNom() + " supprimé avec succès");
        } else {
            System.out.println("Employé non trouvé");
        }
    }

    // Instruction 5: Supprimer un employé d'un département spécifique
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
            affectations.remove(e);
            d.setNombreEmployes(d.getNombreEmployes() - 1);
            System.out.println("Employé " + e.getNom() + " supprimé du département " + d.getNom());
        } else {
            System.out.println("L'employé n'est pas affecté à ce département");
        }
    }

    // Instruction 6: Afficher la liste des employés
    public void afficherEmployes() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun employé enregistré");
            return;
        }

        System.out.println("=== Liste des employés ===");
        for (Employe e : affectations.keySet()) {
            System.out.println("ID: " + e.getId() + " | Nom: " + e.getNom() +
                    " " + e.getPrenom() + " | Grade: " + e.getGrade());
        }
    }

    // Instruction 7: Afficher la liste des départements
    public void afficherDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun département enregistré");
            return;
        }

        System.out.println("=== Liste des départements ===");
        Set<Departement> departementsAffiches = new HashSet<>();

        for (Departement d : affectations.values()) {
            if (departementsAffiches.add(d)) { // Éviter les doublons
                System.out.println("ID: " + d.getId() + " | Nom: " + d.getNom() +
                        " | Nombre d'employés: " + d.getNombreEmployes());
            }
        }
    }

    // Instruction 8: Rechercher un employé
    public boolean rechercherEmploye(Employe e) {
        boolean existe = affectations.containsKey(e);
        System.out.println("Employé " + e.getNom() + " existe: " + existe);
        return existe;
    }

    // Instruction 9: Rechercher un département
    public boolean rechercherDepartement(Departement d) {
        boolean existe = affectations.containsValue(d);
        System.out.println("Département " + d.getNom() + " existe: " + existe);
        return existe;
    }

    // Instruction 10: Trier par ID d'employé
    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> treeMap = new TreeMap<>(new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                return Integer.compare(e1.getId(), e2.getId());
            }
        });

        treeMap.putAll(affectations);
        return treeMap;
    }

    // Méthode pour afficher la TreeMap triée
    public void afficherMapTriee() {
        TreeMap<Employe, Departement> treeMap = trierMap();
        System.out.println("=== Affectations triées par ID d'employé ===");
        for (Map.Entry<Employe, Departement> entry : treeMap.entrySet()) {
            Employe e = entry.getKey();
            Departement d = entry.getValue();
            System.out.println("ID Employé: " + e.getId() + " | Nom: " + e.getNom() +
                    " | Département: " + d.getNom());
        }
    }
}