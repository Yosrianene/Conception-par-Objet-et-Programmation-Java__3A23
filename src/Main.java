public class Main {
    public static void main(String[] args) {

        DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 40);
        Departement d2 = new Departement(2, "RH", 15);
        Departement d3 = new Departement(1, "Informatique", 50); // DUPLICAT

        dhs.ajouterDepartement(d1);
        dhs.ajouterDepartement(d2);
        dhs.ajouterDepartement(d3); // Refusé grâce au HashSet + equals

        System.out.println("\nListe des départements:");
        dhs.displayDepartements();

        System.out.println("\nRecherche 'RH' : " + dhs.rechercherDepartement("RH"));
        System.out.println("Recherche objet d1 : " + dhs.rechercherDepartement(d1));

        dhs.supprimerDepartement(d2);

        System.out.println("\nAprès suppression :");
        dhs.displayDepartements();
    }
}
