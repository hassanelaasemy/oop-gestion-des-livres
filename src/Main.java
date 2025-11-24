//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // --- Déclarer et instancier un adhérent ---
        Adherent adh = new Adherent(
                "El", "Hassan", "hassan@gmail.com",
                "0600000000", 1
        );

        // --- Déclarer et instancier un auteur ---
        Auteur auteur = new Auteur(
                1, "Hugo", "Victor",
                "Victor@gmail.com", "0670508005"
        );

        // --- Déclarer et instancier un livre écrit par l’auteur ---
        Livre livre = new Livre(
                123456,
                "Les Misérables",
                auteur
        );

        // --- Afficher les informations ---
        System.out.println("Informations Adhérent :");
        System.out.println(adh);

        System.out.println("\nInformations Livre :");
        System.out.println(livre);

    }
}