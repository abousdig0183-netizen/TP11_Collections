
package ma.projet;

public class Main {

    public static void main(String[] args) {

        // Creation de la bibliotheque
        Library lib = new Library();

        // Creation des livres
        Book b1 = new Book(
                "978-2123456803",
                "Java Avance",
                "Auteur A"
        );

        Book b2 = new Book(
                "978-2123456804",
                "Python Debutant",
                "Auteur B"
        );

        Book b3 = new Book(
                "978-2123456805",
                "Programmation Java",
                "Auteur C"
        );

        // Ajouter les livres
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        // Ajouter les categories
        lib.addCategory("Informatique");
        lib.addCategory("Programmation");
        lib.addCategory("Informatique");

        // Afficher les livres et categories
        lib.displayBooks();
        lib.displayCategories();

        // Recherche par ISBN
        System.out.println("\n===== RECHERCHE PAR ISBN =====");

        Book found = lib.findByIsbn("978-2123456803");

        if (found != null) {
            System.out.println("Livre trouve : " + found);
        } else {
            System.out.println("Livre introuvable !");
        }

        // Emprunter un livre
        System.out.println("\n===== EMPRUNT =====");

        if (lib.borrowBook(b1, "Alice")) {
            System.out.println("Emprunt accepte pour Alice.");
        } else {
            System.out.println("Emprunt refuse !");
        }

        // Essayer d'emprunter le meme livre
        if (lib.borrowBook(b1, "Bob")) {
            System.out.println("Emprunt accepte pour Bob.");
        } else {
            System.out.println("Impossible : livre deja emprunte !");
        }

        // Afficher les emprunts
        lib.displayLoans();

        // Restituer le livre
        System.out.println("\n===== RESTITUTION =====");

        lib.returnBook(b1);

        // Nouvel emprunt apres restitution
        if (lib.borrowBook(b1, "Bob")) {
            System.out.println("Nouvel emprunt accepte pour Bob.");
        }

        // Affichage final
        lib.displayLoans();
    }
}
