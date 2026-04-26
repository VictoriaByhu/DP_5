import java.util.*;
import java.util.stream.*;

public class Main {

    // 1. Відфільтрувати непарні числа зі списку
    public static List<Integer> filterOddNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 != 0)
                .collect(Collectors.toList());
    }

    // 2. Знайти середнє зі списку дійсних значень
    public static double findAverage(List<Double> numbers) {
        return numbers.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    // 3. Сортування списку рядків в алфавітному порядку
    public static List<String> sortAlphabetically(List<String> strings) {
        return strings.stream()
                .sorted((a, b) -> a.compareTo(b))
                .collect(Collectors.toList());
    }

    // 4. Обчислення суми всіх парних чисел
    public static int sumEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, (a, b) -> a + b);
    }

    // 5. Обчислити факторіал заданого числа
    public static long factorial(int n) {
        return LongStream.rangeClosed(1, n)
                .reduce(1L, (a, b) -> a * b);
    }

    // 6. Множення та підсумовування всіх елементів у списку
    public static void multiplyAndSum(List<Integer> numbers) {
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        long product = numbers.stream()
                .reduce(1, (a, b) -> a * b);

        System.out.println("  Сума: " + sum);
        System.out.println("  Добуток: " + product);
    }

    // 7. Квадрат кожного числа у списку
    public static List<Integer> squareNumbers(List<Integer> numbers) {
        return numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    // 8. Сортування рядків на основі їх довжини в порядку зростання
    public static List<String> sortByLength(List<String> strings) {
        return strings.stream()
                .sorted((a, b) -> Integer.compare(a.length(), b.length()))
                .collect(Collectors.toList());
    }

    // 9. Підрахувати кількість слів у реченні
    public static long countWords(String sentence) {
        return Arrays.stream(sentence.split(" "))
                .filter(word -> !word.isEmpty())
                .count();
    }

    // 10. Знайти перший непорожній рядок у списку
    public static Optional<String> findFirstNonEmpty(List<String> strings) {
        return strings.stream()
                .filter(s -> !s.isEmpty())
                .findFirst();
    }

    // 11. Перевірити, чи всі рядки починаються з великої літери
    public static boolean allStartWithUpperCase(List<String> strings) {
        return strings.stream()
                .allMatch(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)));
    }

    // 12. Знайти друге за величиною число в списку
    public static Optional<Integer> findSecondLargest(List<Integer> numbers) {
        return numbers.stream()
                .sorted((a, b) -> Integer.compare(b, a))
                .distinct()
                .skip(1)
                .findFirst();
    }

    // 13. Знайти найбільше парне число в списку
    public static Optional<Integer> findLargestEven(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .max((a, b) -> Integer.compare(a, b));
    }

    public static void main(String[] args) {

        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Double> doubles = Arrays.asList(1.5, 2.5, 3.0, 4.5, 5.0);
        List<String> strings = Arrays.asList("Banana", "Apple", "Cherry", "Date", "Elderberry");
        List<String> stringsWithEmpty = Arrays.asList("", "", "Hello", "World", "Java");
        List<String> capitalStrings = Arrays.asList("Hello", "World", "Java");
        List<String> mixedStrings = Arrays.asList("hello", "World", "java");

        System.out.println("=== Завдання 1: Непарні числа ===");
        System.out.println("Вхід: " + integers);
        System.out.println("Результат: " + filterOddNumbers(integers));

        System.out.println("\n=== Завдання 2: Середнє значення ===");
        System.out.println("Вхід: " + doubles);
        System.out.println("Результат: " + findAverage(doubles));

        System.out.println("\n=== Завдання 3: Алфавітне сортування ===");
        System.out.println("Вхід: " + strings);
        System.out.println("Результат: " + sortAlphabetically(strings));

        System.out.println("\n=== Завдання 4: Сума парних чисел ===");
        System.out.println("Вхід: " + integers);
        System.out.println("Результат: " + sumEvenNumbers(integers));

        System.out.println("\n=== Завдання 5: Факторіал ===");
        int num = 6;
        System.out.println("Факторіал " + num + " = " + factorial(num));

        System.out.println("\n=== Завдання 6: Множення та сума ===");
        System.out.println("Вхід: " + integers);
        multiplyAndSum(integers);

        System.out.println("\n=== Завдання 7: Квадрат чисел ===");
        System.out.println("Вхід: " + integers);
        System.out.println("Результат: " + squareNumbers(integers));

        System.out.println("\n=== Завдання 8: Сортування за довжиною ===");
        System.out.println("Вхід: " + strings);
        System.out.println("Результат: " + sortByLength(strings));

        System.out.println("\n=== Завдання 9: Кількість слів ===");
        String sentence = "Лямбда вирази це дуже зручно у Java";
        System.out.println("Речення: \"" + sentence + "\"");
        System.out.println("Кількість слів: " + countWords(sentence));

        System.out.println("\n=== Завдання 10: Перший непорожній рядок ===");
        System.out.println("Вхід: " + stringsWithEmpty);
        findFirstNonEmpty(stringsWithEmpty)
                .ifPresent(s -> System.out.println("Результат: " + s));

        System.out.println("\n=== Завдання 11: Всі рядки з великої літери ===");
        System.out.println("Вхід: " + capitalStrings);
        System.out.println("Результат: " + allStartWithUpperCase(capitalStrings));
        System.out.println("Вхід: " + mixedStrings);
        System.out.println("Результат: " + allStartWithUpperCase(mixedStrings));

        System.out.println("\n=== Завдання 12: Друге за величиною число ===");
        System.out.println("Вхід: " + integers);
        findSecondLargest(integers)
                .ifPresent(n -> System.out.println("Результат: " + n));

        System.out.println("\n=== Завдання 13: Найбільше парне число ===");
        System.out.println("Вхід: " + integers);
        findLargestEven(integers)
                .ifPresent(n -> System.out.println("Результат: " + n));
    }
}
