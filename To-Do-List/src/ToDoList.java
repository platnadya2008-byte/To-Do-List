import java.util.Scanner;
public class ToDoList {
    public static void main(String[] args) {
        /*
         * To-Do List: консольное приложение для управления задачами.
         * Версия 1.0
         */

        // Общее время на выполнение всех задач
        int totalTime = 0;
        // Текущая дата
        String currentDate = "2026-11-26";

        // Создание массива "Список задач"
        String[] tasks = {"Пройти обучение", "Подготовиться к собесам", "Получить хороший оффер"};
        System.out.println("Список задач:");
        System.out.println("1. " + tasks[0]);
        System.out.println("2. " + tasks[1]);
        System.out.println("3. " + tasks[2]);

        // Автоматическое проставление номера задачи
        System.out.println("Список задач: ");
        for (int i = 0; i < tasks.length; i++) {
            System.out.println("Задача " + (i + 1) + ": " + tasks[i]);
        }

        // Подсчет количества задач
        int totalTasks = 0;
        for (int i = 0; i < tasks.length; i++) {
            totalTasks++; // Считаем задачи
        }
        System.out.println("Всего задач: " + totalTasks);

        // Делаем наш список интерактивным
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите новую задачу:");
        String newTask = scanner.nextLine();
        System.out.println("Введите приоритет (1-3):");
        int newPriority = scanner.nextInt();
        scanner.nextLine(); // Очистка буфера
        System.out.println("Новая задача: " + '\\' + newTask + '\\' + '\n' + "Приоритет: " + newPriority);
        scanner.close();

        // Задача 1
        String task1 = "Пройти обучение";
        // Статус выполнения
        boolean isCompleted1 = false;
        // Срок выполнения
        String dedline1 = "2026-12-12";
        // Приоритетность выполнения (1-высокий)
        int priority1 = 1;
        // Категория задачи
        String category1 = "Обучение";
        // Заметки к задаче
        var notes1 = "Срок выполнения задачи допустимо сдвигать, если хотя бы один ребенок находится дома на больничном.";
        // Время на выполнение задачи
        totalTime += 30;
        System.out.println("Задача: \"" + task1 + "\"" + '\n' + "Категория: " + category1 + '\n' + "Приоритет: " + priority1 + '\n' + "Срок: " + dedline1 + '\n' + "Заметки: " + notes1 + '\n');
        // Проверка на приоритетность
        boolean isHighPriority1 = priority1 == 1;
        // Проверка на истечение срока выполнения задачи
        boolean isExpired1 = dedline1.compareTo(currentDate) < 0; // указываем сегодняшнюю дату
        System.out.println("Высокий приоритет: " + isHighPriority1 + '\n' + "Просрочено: " + isExpired1 + '\n');

        if (priority1 == 1) {
            System.out.println("Срочно выполнить до " + dedline1 + '\n');
        } else if (priority1 <= 3 && dedline1.compareTo(currentDate) > 0) {
            System.out.println("В процессе" + '\n');
        } else {
            System.out.println("Отложено" + '\n');
        }

        switch (priority1) {
            case 1 -> System.out.println("Срочно");
            case 2 -> System.out.println("Средний приоритет");
            case 3 -> System.out.println("Низкий приоритет");
            default -> System.out.println("Неизвестный приоритет");
        }


        // Задача 2
        String task2 = "Подготовиться к собесам";
        // Статус выполнения
        boolean isCompleted2 = false;
        // Срок выполнения
        String dedline2 = "2027-01-15";
        // Приоритетность выполнения (2-средний)
        int priority2 = 2;
        // Категория задачи
        String category2 = "Собеседование";
        // Заметки к задаче
        var notes2 = "Срок выполнения задачи сдвигать нежелательно!";
        // Время на выполнение задачи
        totalTime += 30;
        System.out.println("Задача: \"" + task2 + "\"" + '\n' + "Категория: " + category2 + '\n' + "Приоритет: " + priority2 + '\n' + "Срок: " + dedline2 + '\n' + "Заметки: " + notes2 + '\n');
        // Проверка на приоритетность
        boolean isHighPriority2 = priority2 == 1;
        // Проверка на истечение срока выполнения задачи
        boolean isExpired2 = dedline2.compareTo(currentDate) < 0; // указываем сегодняшнюю дату
        System.out.println("Высокий приоритет: " + isHighPriority2 + '\n' + "Просрочено: " + isExpired2 + '\n');

        if (priority2 == 1) {
            System.out.println("Срочно выполнить до " + dedline2 + '\n');
        } else if (priority2 <= 3 && dedline2.compareTo(currentDate) > 0) {
            System.out.println("В процессе" + '\n');
        } else {
            System.out.println("Отложено" + '\n');
        }


        // Задача 3
        String task3 = "Получить хороший оффер";
        // Статус выполнения задачи
        boolean isCompleted3 = false;
        // Срок выполнения
        String dedline3 = "2027-02-12";
        // Приоритетность выполнения (2-средняя)
        int priority3 = 2;
        // Категория задачи
        String category3 = "Работа";
        // Заметки к задаче
        var notes3 = "Срок выполнения задачи сдвигать недопустимо!";
        // Время на выполнение задачи
        totalTime += 30;
        System.out.println("Задача: \"" + task3 + "\"" + '\n' + "Категория: " + category3 + '\n' + "Приоритет: " + priority3 + '\n' + "Срок: " + dedline3 + '\n' + "Заметки: " + notes3 + '\n');
        // Проверка на приоритетность
        boolean isHighPriority3 = priority3 == 1;
        // Проверка на истечение срока выполнения задачи
        boolean isExpired3 = dedline3.compareTo(currentDate) < 0; // указываем сегодняшнюю дату
        System.out.println("Высокий приоритет: " + isHighPriority3 + '\n' + "Просрочено: " + isExpired3 + '\n');

        if (priority3 == 1) {
            System.out.println("Срочно выполнить до " + dedline3 + '\n');
        } else if (priority3 <= 3 && dedline3.compareTo(currentDate) > 0) {
            System.out.println("В процессе" + '\n');
        } else {
            System.out.println("Отложено" + '\n');
        }

        System.out.println("Общее время: " + totalTime + " минут");
    }
}