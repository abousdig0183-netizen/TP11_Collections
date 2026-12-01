
package ma.projet;

import java.util.HashMap;
import java.util.Map;

public class BilingualDictionary {

    public static void main(String[] args) {

        // Creation du dictionnaire
        Map<String, String> dictionary = new HashMap<>();

        // Ajouter les mots et leurs traductions
        dictionary.put("cat", "chat");
        dictionary.put("dog", "chien");
        dictionary.put("bird", "oiseau");

        // Rechercher une traduction
        System.out.println("Traduction de 'dog' : "
                + dictionary.get("dog"));

        // Afficher tout le dictionnaire
        System.out.println("\n--- Dictionnaire complet ---");

        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            System.out.println(entry.getKey() + " -> "
                    + entry.getValue());
        }
    }
}
