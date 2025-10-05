package main;

import model.Abiturient;
import java.util.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static int inputInt(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            try {
                int val = Integer.parseInt(sc.nextLine());
                if (val < min || val > max) {
                    System.out.println("Значення має бути в межах [" + min + "; " + max + "].");
                } else return val;
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число!");
            }
        }
    }

    private static double inputDouble(String msg, double min, double max) {
        while (true) {
            System.out.print(msg);
            try {
                double val = Double.parseDouble(sc.nextLine());
                if (val < min || val > max) {
                    System.out.println("Значення має бути в межах [" + min + "; " + max + "].");
                } else return val;
            } catch (NumberFormatException e) {
                System.out.println("Введіть число!");
            }
        }
    }

    private static String inputNonEmpty(String msg) {
        while (true) {
            System.out.print(msg);
            String val = sc.nextLine().trim();
            if (val.isEmpty()) System.out.println("Поле не може бути порожнім!");
            else return val;
        }
    }

    public static Abiturient[] inputAbiturients() {
        int n = inputInt("Введіть кількість абітурієнтів: ", 1, 100);
        Abiturient[] arr = new Abiturient[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n=== Абітурієнт #" + (i + 1) + " ===");
            int id = inputInt("ID: ", 1, Integer.MAX_VALUE);
            String surname = inputNonEmpty("Прізвище: ");
            String name = inputNonEmpty("Ім'я: ");
            String patronymic = inputNonEmpty("По батькові: ");
            String address = inputNonEmpty("Адреса: ");
            String phone = inputNonEmpty("Телефон: ");
            double avgScore = inputDouble("Середній бал (0–100): ", 0, 100);

            arr[i] = new Abiturient(id, surname, name, patronymic, address, phone, avgScore);
        }
        return arr;
    }

    public static void printByName(Abiturient[] arr, String name) {
        System.out.println("\n=== Абітурієнти з ім'ям: " + name + " ===");
        boolean found = false;
        for (Abiturient a : arr) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println(a);
                found = true;
            }
        }
        if (!found) System.out.println("Абітурієнтів з таким ім'ям не знайдено.");
    }

    public static void printByAvgScoreGreaterThan(Abiturient[] arr, double minScore) {
        System.out.println("\n=== Абітурієнти із середнім балом > " + minScore + " ===");
        boolean found = false;
        for (Abiturient a : arr) {
            if (a.getAvgScore() > minScore) {
                System.out.println(a);
                found = true;
            }
        }
        if (!found) System.out.println("Абітурієнтів із таким середнім балом не знайдено.");
    }

    public static void printTopNByAvgScore(Abiturient[] arr, int n) {
        System.out.println("\n=== Топ " + n + " абітурієнтів за середнім балом ===");
        if (n > arr.length) {
            System.out.println("Введено більше, ніж кількість абітурієнтів (" + arr.length + "). Показуємо всіх.");
            n = arr.length;
        }

        Arrays.stream(arr)
                .sorted(Comparator.comparingDouble(Abiturient::getAvgScore).reversed())
                .limit(n)
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        Abiturient[] abiturients = inputAbiturients();

        String name = inputNonEmpty("\nВведіть ім'я для пошуку: ");
        printByName(abiturients, name);

        double minScore = inputDouble("\nВведіть мінімальний середній бал (0–100): ", 0, 100);
        printByAvgScoreGreaterThan(abiturients, minScore);

        int n = inputInt("\nВведіть кількість абітурієнтів для топ-рейтингу: ", 1, abiturients.length);
        printTopNByAvgScore(abiturients, n);
    }
}
