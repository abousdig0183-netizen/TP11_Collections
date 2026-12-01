
package ma.projet;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private List<Task> tasks;

    // Constructeur
    public TaskManager() {
        tasks = new ArrayList<>();
    }

    // Ajouter une tache
    public void ajouterTache(Task task) {
        tasks.add(task);
    }

    // Marquer une tache comme terminee
    public void terminerTache(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).setCompleted(true);
        } else {
            System.out.println("Index invalide !");
        }
    }

    // Afficher toutes les taches
    public void afficherTaches() {
        System.out.println("===== TOUTES LES TACHES =====");

        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    // Filtrer les taches non terminees
    public List<Task> getTachesNonTerminees() {

        List<Task> resultat = new ArrayList<>();

        for (Task t : tasks) {
            if (!t.isCompleted()) {
                resultat.add(t);
            }
        }

        return resultat;
    }

    // Programme principal
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        // Ajouter des taches
        manager.ajouterTache(
                new Task("Apprendre Java Collections"));

        manager.ajouterTache(
                new Task("Faire les courses"));

        manager.ajouterTache(
                new Task("Reviser Java"));

        // Terminer la premiere tache
        manager.terminerTache(0);

        // Afficher toutes les taches
        manager.afficherTaches();

        // Afficher les taches non terminees
        System.out.println("\n===== TACHES NON TERMINEES =====");

        for (Task t : manager.getTachesNonTerminees()) {
            System.out.println(t);
        }
    }
}
