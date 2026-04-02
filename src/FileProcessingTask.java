import java.io.*;
import java.util.*;

public class FileProcessingTask {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        try {
            System.out.print("Введіть ім'я файлу для створення (наприклад, input.txt): ");
            String inputFileName = console.nextLine();

            System.out.print("Введіть ім'я файлу для результату (наприклад, output.txt): ");
            String outputFileName = console.nextLine();

            System.out.print("Скільки випадкових чисел згенерувати? ");
            int count = getIntInput(console);

            generateRandomFile(inputFileName, count);
            System.out.println("--- Файл \"" + inputFileName + "\" успішно створено та заповнено. ---");

            System.out.println("Читання даних з файлу...");
            List<Integer> numbers = readFile(inputFileName);
            System.out.println("Прочитано чисел: " + numbers.size());

            System.out.println("Виконується впорядкування за зростанням...");
            Collections.sort(numbers);

            writeFile(outputFileName, numbers);
            System.out.println("--- Результат збережено у файл \"" + outputFileName + "\". ---");

            System.out.println("\nПрограма завершила роботу успішно.");

        } catch (IOException e) {
            System.err.println("Помилка при роботі з файлами: " + e.getMessage());
        } finally {
            console.close();
        }
    }

    private static void generateRandomFile(String fileName, int count) throws IOException {
        Random random = new Random();
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (int i = 0; i < count; i++) {
                writer.print(random.nextInt(1000) + " "); // Числа від 0 до 999
            }
        }
    }

    private static List<Integer> readFile(String fileName) throws IOException {
        List<Integer> numbers = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            while (fileScanner.hasNextInt()) {
                numbers.add(fileScanner.nextInt());
            }
        }
        return numbers;
    }

    private static void writeFile(String fileName, List<Integer> numbers) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (int num : numbers) {
                writer.print(num + " ");
            }
        }
    }

    private static int getIntInput(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Помилка: введіть ціле число!");
            sc.next();
        }
        return sc.nextInt();
    }
}