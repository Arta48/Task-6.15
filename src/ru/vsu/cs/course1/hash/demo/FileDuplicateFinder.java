package ru.vsu.cs.course1.hash.demo;

import java.io.*;
import java.security.MessageDigest;
import java.util.*;

public class FileDuplicateFinder {

    /**
     * Вычисляет MD5-хеш файла.
     * Использует буферизованный поток FileInputStream для экономии памяти
     * и корректной обработки файлов любого размера.
     */
    public static String getFileMD5(File file) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            // Потоковое чтение через BufferedInputStream
            try (InputStream fis = new BufferedInputStream(new FileInputStream(file))) {
                byte[] buffer = new byte[8192];
                int numRead;
                while ((numRead = fis.read(buffer)) != -1) {
                    md.update(buffer, 0, numRead);
                }
            }
            byte[] hashBytes = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            // В случае ошибки, пропуск файла
            return null;
        }
    }

    /**
     * Рекурсивно обходит файловую систему, вычисляет MD5 для файлов
     * и группирует их пути в переданную структуру Map.
     */
    private static void scanDirectory(File dir, Map<String, List<String>> map) {
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isDirectory()) {
                scanDirectory(file, map);
            } else if (file.isFile()) {
                String md5 = getFileMD5(file);
                if (md5 != null) {
                    List<String> paths = map.get(md5);
                    if (paths == null) {
                        paths = new ArrayList<>();
                        map.put(md5, paths);
                    }
                    paths.add(file.getAbsolutePath());
                }
            }
        }
    }

    /**
     * Основной метод, который запускает сканирование и выводит дубликаты.
     * Принимает любую реализацию интерфейса Map.
     */
    public static void findAndPrintDuplicates(String directoryPath, Map<String, List<String>> map) {
        File root = new File(directoryPath);
        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Ошибка: Указанный путь не существует или не является директорией.");
            return;
        }

        map.clear();
        scanDirectory(root, map);

        boolean hasDuplicates = false;

        // Обход через entrySet()
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            List<String> paths = entry.getValue();
            if (paths.size() > 1) {
                hasDuplicates = true;
                System.out.println("MD5-хеш: " + entry.getKey());
                for (String path : paths) {
                    System.out.println("  - " + path);
                }
                System.out.println();
            }
        }

        if (!hasDuplicates) {
            System.out.println("Дубликаты файлов не найдены.");
        }
    }
}
