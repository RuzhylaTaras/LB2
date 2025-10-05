package main;

import model.Abiturient;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static Abiturient[] createAbiturients() {
        return new Abiturient[]{
                new Abiturient(1, "Петренко", "Іван", "Іванович", "Київ", "0671234567", 85.5),
                new Abiturient(2, "Сидоренко", "Марія", "Петрівна", "Львів", "0959876543", 92.0),
                new Abiturient(3, "Коваленко", "Іван", "Миколайович", "Одеса", "0631112233", 78.2),
                new Abiturient(4, "Шевченко", "Олег", "Вікторович", "Харків", "0503331122", 95.7),
                new Abiturient(5, "Іваненко", "Марія", "Іванівна", "Дніпро", "0988885544", 89.3)
        };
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
        if (!found) System.out.println("Не знайдено.");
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
        if (!found) System.out.println("Не знайдено.");
    }

    public static void printTopNByAvgScore(Abiturient[] arr, int n) {
        System.out.println("\n=== Топ " + n + " абітурієнтів за середнім балом ===");
        Arrays.stream(arr)
                .sorted(Comparator.comparingDouble(Abiturient::getAvgScore).reversed())
                .limit(n)
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        Abiturient[] abiturients = createAbiturients();
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть ім'я для пошуку: ");
        String name = sc.nextLine();
        printByName(abiturients, name);

        System.out.print("\nВведіть мінімальний середній бал: ");
        double minScore = Double.parseDouble(sc.nextLine());
        printByAvgScoreGreaterThan(abiturients, minScore);

        System.out.print("\nВведіть кількість абітурієнтів для топ-рейтингу: ");
        int n = Integer.parseInt(sc.nextLine());
        printTopNByAvgScore(abiturients, n);
    }
}
