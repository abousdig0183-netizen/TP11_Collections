
package ma.projet;

import java.util.ArrayList;
import java.util.List;

public class ShoppingListApp {

    public static void main(String[] args) {

        // 1. Creation de la liste
        List<String> shoppingList = new ArrayList<>();

        // 2. Ajout des articles
        shoppingList.add("Pommes");
        shoppingList.add("Lait");
        shoppingList.add("Pain");

        // 3. Affichage des articles
        System.out.println("===== LISTE DE COURSES =====");

        for (String item : shoppingList) {
            System.out.println("- " + item);
        }

        // 4. Suppression d'un article
        shoppingList.remove("Lait");

        System.out.println("\nApres suppression de Lait :");

        for (String item : shoppingList) {
            System.out.println("- " + item);
        }

        // 5. Recherche d'un article
        boolean hasApples = shoppingList.contains("Pommes");

        System.out.println("\nContient des pommes ? " + hasApples);

        // 6. Recherche par index
        System.out.println("Article a l'index 0 : "
                + shoppingList.get(0));

        // 7. Taille de la liste
        System.out.println("Taille finale de la liste : "
                + shoppingList.size());
    }
}
