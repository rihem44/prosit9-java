public class Main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 30);
        Departement d2 = new Departement(2, "RH", 15);
        Departement d3 = new Departement(3, "Finance", 20);

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);

        System.out.println("📌 Liste initiale :");
        gestion.afficherDepartements();

        System.out.println("\n📌 Tri par ID :");
        gestion.trierDepartementsParId();
        gestion.afficherDepartements();

        System.out.println("\n📌 Tri par Nom + Nombre Employés :");
        gestion.trierDepartementsParNomEtNombreEmployes();
        gestion.afficherDepartements();

        System.out.println("\n📌 Recherche 'RH' : " + gestion.rechercherDepartement("RH"));
        System.out.println("📌 Recherche d2 : " + gestion.rechercherDepartement(d2));
    }
}
