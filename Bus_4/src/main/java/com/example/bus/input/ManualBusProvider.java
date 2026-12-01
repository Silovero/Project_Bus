package com.example.bus.input;

import com.example.bus.Bus;
import com.example.bus.ValidationException;
import java.util.Scanner;

public class ManualBusProvider implements BusArrayProvider {
    private final Scanner scanner;

    public ManualBusProvider(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Bus[] provide(int length) {
        Bus[] buses = new Bus[length];
        for (int i = 0; i < length; i++) {
            System.out.println("Автобус #" + (i + 1));
            buses[i] = readBus();
        }
        return buses;
    }

    private Bus readBus() {
        while (true) {
            try {
                System.out.print("  Номер (например, 1234AB): ");
                String number = scanner.nextLine().trim();
                System.out.print("  Модель: ");
                String model = scanner.nextLine().trim();
                System.out.print("  Пробег: ");
                int mileage = Integer.parseInt(scanner.nextLine().trim());
                return new Bus.Builder()
                        .setNumber(number)
                        .setModel(model)
                        .setMileage(mileage)
                        .build();
            } catch (ValidationException | NumberFormatException e) {
                System.out.println("  Ошибка: " + e.getMessage() + ". Попробуйте снова.");
            }
        }
    }
}