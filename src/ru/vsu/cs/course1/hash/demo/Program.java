package ru.vsu.cs.course1.hash.demo;

import ru.vsu.cs.course1.hash.SimpleHashMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Program {

    /**
     * Основная функция программы
     *
     * @param args Параметры командной строки
     * @throws Exception
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь для поиска дубликатов: ");
        String dirPath = scanner.nextLine().trim();

        System.out.println("\nВариант 1: java.util.HashMap:\n");
        Map<String, List<String>> standardMap = new HashMap<>();
        long startTime = System.currentTimeMillis();

        FileDuplicateFinder.findAndPrintDuplicates(dirPath, standardMap);

        long endTime = System.currentTimeMillis();
        System.out.printf("Время выполнения (HashMap): %d мс\n", (endTime - startTime));

        System.out.println("\nВариант 2: SimpleHashMap:\n");
        // Инициализируем самописную таблицу с запасом ёмкости (10000 корзин), из-за отсутствия автоматического расширения (rehash)
        Map<String, List<String>> customMap = new SimpleHashMap<>(10000);
        startTime = System.currentTimeMillis();

        FileDuplicateFinder.findAndPrintDuplicates(dirPath, customMap);

        endTime = System.currentTimeMillis();
        System.out.printf("Время выполнения (SimpleHashMap): %d мс\n", (endTime - startTime));
    }
}
