public class Main {
    public static void main(String[] args) {
        // Création de l'instance AffectationHashMap
        AffectationHashMap gestionAffectations = new AffectationHashMap();

        // Création de quelques départements
        Departement informatique = new Departement(1, "Informatique", 0);
        Departement rh = new Departement(2, "Ressources Humaines", 0);
        Departement finance = new Departement(3, "Finance", 0);

        // Création de quelques employés
        Employe emp1 = new Employe(101, "Dupont", "Jean", "Informatique", 3);
        Employe emp2 = new Employe(102, "Martin", "Marie", "Ressources Humaines", 2);
        Employe emp3 = new Employe(103, "Bernard", "Pierre", "Finance", 4);
        Employe emp4 = new Employe(104, "Dubois", "Sophie", "Informatique", 2);

        // Instruction 2 & 3: Ajout d'employés et test
        System.out.println("=== AJOUT D'EMPLOYÉS ===");
        gestionAffectations.ajouterEmployeDepartement(emp1, informatique);
        gestionAffectations.ajouterEmployeDepartement(emp2, rh);
        gestionAffectations.ajouterEmployeDepartement(emp3, finance);
        gestionAffectations.ajouterEmployeDepartement(emp4, informatique);

        // Test: Essayer d'ajouter le même employé dans deux départements différents
        System.out.println("\n=== TEST: AJOUT DU MÊME EMPLOYÉ DANS DEUX DÉPARTEMENTS ===");
        gestionAffectations.ajouterEmployeDepartement(emp1, rh); // Doit échouer

        // Affichage des affectations
        System.out.println("\n=== AFFICHAGE DES AFFECTATIONS ===");
        gestionAffectations.afficherEmployesEtDepartements();

        // Instruction 6 & 7: Affichage des employés et départements
        System.out.println("\n=== AFFICHAGE DES EMPLOYÉS ===");
        gestionAffectations.afficherEmployes();

        System.out.println("\n=== AFFICHAGE DES DÉPARTEMENTS ===");
        gestionAffectations.afficherDepartements();

        // Instruction 8 & 9: Recherche
        System.out.println("\n=== RECHERCHE ===");
        gestionAffectations.rechercherEmploye(emp1);
        gestionAffectations.rechercherEmploye(new Employe(999, "Inconnu", "Test", "Test", 1));

        gestionAffectations.rechercherDepartement(informatique);
        gestionAffectations.rechercherDepartement(new Departement(999, "Inexistant", 0));

        // Instruction 10: Tri
        System.out.println("\n=== TRI PAR ID EMPLOYÉ ===");
        gestionAffectations.afficherMapTriee();

        // Instruction 4 & 5: Suppression
        System.out.println("\n=== SUPPRESSION ===");
        gestionAffectations.supprimerEmploye(emp3);

        Employe emp5 = new Employe(105, "Leroy", "Paul", "Finance", 3);
        gestionAffectations.ajouterEmployeDepartement(emp5, finance);
        gestionAffectations.supprimerEmployeEtDepartement(emp5, finance);

        // Affichage final
        System.out.println("\n=== SITUATION FINALE ===");
        gestionAffectations.afficherEmployesEtDepartements();
    }
}