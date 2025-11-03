import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<String> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    // Constructeur : charge les tâches au démarrage
    public TaskManager() {
        loadTasksFromFile();
    }

    // 🔹 Lire les tâches depuis le fichier
    private void loadTasksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // Si le fichier n’existe pas encore, on ignore

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    tasks.add(line);
                }
            }
            System.out.println("📂 " + tasks.size() + " tâche(s) chargée(s) depuis le fichier.");
        } catch (IOException e) {
            System.out.println("⚠️ Erreur lors du chargement des tâches : " + e.getMessage());
        }
    }

    // 🔹 Sauvegarder les tâches dans le fichier
    public void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String task : tasks) {
                writer.write(task);
                writer.newLine();
            }
            System.out.println("💾 Tâches sauvegardées dans le fichier avec succès !");
        } catch (IOException e) {
            System.out.println("⚠️ Erreur lors de la sauvegarde des tâches : " + e.getMessage());
        }
    }

    // 🔹 Afficher toutes les tâches
    public void viewTasks() {
        System.out.println("\n--- Vos Tâches ---");
        if (tasks.isEmpty()) {
            System.out.println("Aucune tâche pour le moment.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    // 🔹 Ajouter une tâche
    public void addTask(String description) {
        if (!description.trim().isEmpty()) {
            tasks.add(description);
            System.out.println("✅ Tâche ajoutée avec succès !");
        } else {
            System.out.println("⚠️ La description ne peut pas être vide.");
        }
    }

    // 🔹 Modifier une tâche
    public void editTask(int index, String newDescription) {
        if (index >= 0 && index < tasks.size()) {
            if (!newDescription.trim().isEmpty()) {
                tasks.set(index, newDescription);
                System.out.println("✏️ Tâche modifiée avec succès !");
            } else {
                System.out.println("⚠️ La nouvelle description ne peut pas être vide.");
            }
        } else {
            System.out.println("⚠️ Numéro de tâche invalide.");
        }
    }

    // 🔹 Supprimer une tâche
    public void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            String removed = tasks.remove(index);
            System.out.println("🗑️ Tâche \"" + removed + "\" supprimée !");
        } else {
            System.out.println("⚠️ Numéro de tâche invalide.");
        }
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}
