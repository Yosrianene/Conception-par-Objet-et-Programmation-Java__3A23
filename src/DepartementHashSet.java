import java.util.HashSet;

public class DepartementHashSet implements IDepartement<Departement> {

    private HashSet<Departement> departements;

    public DepartementHashSet() {
        departements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement d) {
        if (departements.add(d)) {
            System.out.println("Département ajouté : " + d.getNom());
        } else {
            System.out.println("❌ Ce département existe déjà : " + d.getNom());
        }
    }

    @Override
    public boolean rechercherDepartement(String nom) {
        for (Departement d : departements) {
            if (d.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        if (departements.remove(d)) {
            System.out.println("Département supprimé : " + d.getNom());
        } else {
            System.out.println("❌ Département introuvable : " + d.getNom());
        }
    }

    @Override
    public void displayDepartements() {
        if (departements.isEmpty()) {
            System.out.println("Aucun département enregistré.");
        } else {
            for (Departement d : departements) {
                System.out.println(d);
            }
        }
    }
}
