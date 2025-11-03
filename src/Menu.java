import java.util.Scanner;

public class Menu {
    private TaskManager manager;
    private Scanner scanner;

    public Menu(TaskManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            processChoice(choice);
        } while (choice != 5);

        // 🔹 Sauvegarde automatique à la fin
        manager.saveTasksToFile();
        System.out.println("👋 Au revoir !");
        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n--- Gestionnaire de Tâches ---");
        System.out.println("1. Voir les tâches");
        System.out.println("2. Ajouter une tâche");
        System.out.println("3. Modifier une tâche");
        System.out.println("4. Supprimer une tâche");
        System.out.println("5. Quitter");
        System.out.print("➡️  Entrez votre choix : ");
    }

    private int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("⚠️ Saisie invalide. Veuillez entrer un nombre (1-5).");
            scanner.nextLine();
            System.out.print("➡️  Entrez votre choix : ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    private void processChoice(int choice) {
        switch (choice) {
            case 1:
                manager.viewTasks();
                break;
            case 2:
                addTask();
                break;
            case 3:
                editTask();
                break;
            case 4:
                deleteTask();
                break;
            case 5:
                break;
            default:
                System.out.println("⚠️ Choix invalide. Veuillez réessayer.");
        }
    }

    private void addTask() {
        System.out.print("📝 Entrez la description de la nouvelle tâche : ");
        String desc = scanner.nextLine();
        manager.addTask(desc);
    }

    private void editTask() {
        manager.viewTasks();
        if (manager.isEmpty()) return;

        System.out.print("✏️ Entrez le numéro de la tâche à modifier : ");
        int index = getValidIndex();
        if (index == -1) return;

        System.out.print("✏️ Entrez la nouvelle description : ");
        String newDesc = scanner.nextLine();
        manager.editTask(index, newDesc);
    }

    private void deleteTask() {
        manager.viewTasks();
        if (manager.isEmpty()) return;

        System.out.print("🗑️ Entrez le numéro de la tâche à supprimer : ");
        int index = getValidIndex();
        if (index == -1) return;

        manager.deleteTask(index);
    }

    private int getValidIndex() {
        if (!scanner.hasNextInt()) {
            System.out.println("⚠️ Saisie invalide. Veuillez entrer un nombre.");
            scanner.nextLine();
            return -1;
        }
        int index = scanner.nextInt() - 1;
        scanner.nextLine();
        return index;
    }
}
