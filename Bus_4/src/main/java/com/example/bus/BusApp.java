package com.example.bus;

import com.example.bus.input.BusArrayProvider;
import com.example.bus.input.FileBusProvider;
import com.example.bus.input.ManualBusProvider;
import com.example.bus.input.RandomBusProvider;
import com.example.bus.sort.SortByMileageStrategy;
import com.example.bus.sort.SortByModelStrategy;
import com.example.bus.sort.SortByNumberStrategy;
import com.example.bus.sort.SortStrategy;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class BusApp {
    private final Scanner scanner;

    public BusApp(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        new BusApp(new Scanner(System.in)).run();
    }

    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> handleSort();
                case 0 -> {
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Неизвестный пункт меню.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Сортировка автобусов ===");
        System.out.println("1. Выполнить сортировку");
        System.out.println("0. Выход");
    }

    private void handleSort() {
        try {
            Bus[] buses = readBuses();
            if (buses.length == 0) {
                System.out.println("Массив пуст.");
                return;
            }

            System.out.println("Исходный массив:");
            printArray(buses);

            SortStrategy strategy = selectStrategy();
            strategy.sort(buses);

            System.out.println("Отсортировано (" + strategy.getName() + "):");
            printArray(buses);
                } catch (IOException | IllegalArgumentException | ValidationException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private Bus[] readBuses() throws IOException {
        int source = readInt("Источник данных (1 - файл, 2 - рандом, 3 - вручную): ");
        int length = readInt("Длина массива: ");
        if (length <= 0) {
            throw new IllegalArgumentException("Длина должна быть положительной");
        }

        BusArrayProvider provider = switch (source) {
            case 1 -> {
                System.out.print("Путь к файлу: ");
                String path = scanner.nextLine().trim();
                yield new FileBusProvider(Path.of(path));
            }
            case 2 -> new RandomBusProvider();
            case 3 -> new ManualBusProvider(scanner);
            default -> throw new IllegalArgumentException("Неверный источник данных");
        };
        return provider.provide(length);
    }

    private SortStrategy selectStrategy() {
        System.out.println("Выберите поле сортировки:");
        System.out.println("1. Номер");
        System.out.println("2. Модель");
        System.out.println("3. Пробег");
        int choice = readInt("Выбор: ");
        return switch (choice) {
            case 1 -> new SortByNumberStrategy();
            case 2 -> new SortByModelStrategy();
            case 3 -> new SortByMileageStrategy();
            default -> throw new IllegalArgumentException("Неверный выбор поля сортировки");
        };
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private void printArray(Bus[] buses) {
        for (Bus bus : buses) {
            System.out.println("  " + bus);
        }
    }
}