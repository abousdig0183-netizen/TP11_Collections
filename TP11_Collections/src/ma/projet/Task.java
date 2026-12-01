
package ma.projet;

public class Task {

    private String title;
    private boolean completed;

    // Constructeur
    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setter
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // Affichage de la tache
    @Override
    public String toString() {
        return "[" + (completed ? "X" : " ") + "] " + title;
    }
}
