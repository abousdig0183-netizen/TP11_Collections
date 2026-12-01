
package ma.projet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Library {

    // Liste de tous les livres
    private List<Book> books = new ArrayList<>();

    // Categories sans doublons
    private Set<String> categories = new HashSet<>();

    // Recherche rapide par ISBN
    private Map<String, Book> isbnIndex = new HashMap<>();

    // Gestion des emprunts
    private Map<Book, String> loans = new HashMap<>();

    // Ajouter un livre
    public void addBook(Book book) {
        if (isbnIndex.containsKey(book.getIsbn())) {
            System.out.println("Ce livre existe deja !");
            return;
        }

        books.add(book);
        isbnIndex.put(book.getIsbn(), book);
    }

    // Ajouter une categorie
    public void addCategory(String category) {
        categories.add(category);
    }

    // Afficher tous les livres
    public void displayBooks() {
        System.out.println("\n===== INVENTAIRE DES LIVRES =====");

        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Afficher les categories
    public void displayCategories() {
        System.out.println("\n===== CATEGORIES =====");

        for (String category : categories) {
            System.out.println(category);
        }
    }

    // Recuperer la liste des livres
    public List<Book> getBooks() {
        return books;
    }

    // Recuperer les categories
    public Set<String> getCategories() {
        return categories;
    }

    // Recherche par ISBN
    public Book findByIsbn(String isbn) {
        return isbnIndex.get(isbn);
    }

    // Emprunter un livre
    public boolean borrowBook(Book book, String borrower) {

        if (book == null || !isbnIndex.containsKey(book.getIsbn())) {
            System.out.println("Livre introuvable !");
            return false;
        }

        if (!loans.containsKey(book)) {
            loans.put(book, borrower);
            return true;
        }

        return false;
    }

    // Restituer un livre
    public void returnBook(Book book) {

        if (loans.containsKey(book)) {
            loans.remove(book);
            System.out.println("Livre restitue avec succes !");
        } else {
            System.out.println("Ce livre n'est pas emprunte !");
        }
    }

    // Afficher les emprunts
    public void displayLoans() {
        System.out.println("\n===== LIVRES EMPRUNTES =====");

        if (loans.isEmpty()) {
            System.out.println("Aucun emprunt.");
            return;
        }

        for (Map.Entry<Book, String> entry : loans.entrySet()) {
            System.out.println(entry.getKey().getTitle()
                    + " -> Emprunte par : " + entry.getValue());
        }
    }
}
