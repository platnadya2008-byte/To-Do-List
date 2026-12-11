import java.util.Scanner;

public class ToDoList {
    static Scanner scanner = new Scanner(System.in);
    static final int MAX = 100;
    static String[] tasks = new String[MAX];
    static boolean[] done = new boolean[MAX];
    static int count = 0;

    public static void main(String[] args) {

        while (true) {
            printMenu();
            int choise = readInt("Выберите пункт меню: ");

            switch (choise) {
                case 1 -> addTasks();
                case 2 -> showTasks();
                case 3 -> deleteTasks();
                case 4 -> completeTasks();
                case 0 -> {
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Неверный пункт меню. Введите пункт заново: ");
            }
        }
    }
    static void printMenu() {
        System.out.println("\n"+">>> Меню:");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Удалить задачу (по номеру)");
        System.out.println("4. Отметить задачу, как выполненную");
        System.out.println("0. Выход");
    }

    static void addTasks() {
        if (count >= MAX) {
            System.out.println("Список задач переполнен!");
            return;
        }
        System.out.print("Введите описание новой задачи: ");
        String newTask = scanner.nextLine();
        if (newTask.isBlank()) {
            System.out.println("Недопустимое описание новой задачи");
            return;
        }
        tasks[count] = newTask;
        done[count] = false;
        count++;
        System.out.println("Задача добавлена!");
    }

    static void showTasks() {
        if (count == 0) {
            System.out.println("Список задач пуст.");
            return;
        }
        System.out.println("Список задач:");
        for (int i = 0 ; i < count; i++) {
            String completed = done[i] ? "[X]" : "[ ]";
            System.out.println((i+1) + ". " + completed + " " + tasks[i]);
        }
    }

    static void deleteTasks() {
        if (count == 0) {
            System.out.println("Список задач пуст.");
            return;
        }
        int deleteTask = readInt("Введите номер задачи на удаление из списка: ");
        if (deleteTask < 1 || deleteTask > count) {
            System.out.println("Задача не найдена!");
            return;
        }
        int number = deleteTask - 1;
        String removed = tasks[number];
        for (int i = number; i < (count-1); i++) {
            tasks[i] = tasks[i+1];
            done[i] = done[i+1];
        }
            tasks[count - 1] = null;
            done[count - 1] = false;
            count--;
            System.out.println("Задача удалена!");
    }

    static void completeTasks() {
        if (count == 0) {
            System.out.println("Список задач пуст.");
            return;
        }
        int completedTask = readInt("Введите номер выполненной задачи: ");
        if (completedTask < 1 || completedTask > count) {
                System.out.println("Задача не найдена!");
                return;
        }
        int number = completedTask - 1;
        if (done[number]) {
            System.out.println("Задача уже выполнена!");
            return;
        }
        if (done[number] = true) {
            System.out.println("Задача отмечена, как выполненная!");
        }
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = ToDoList.scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            }
        }
    }
}