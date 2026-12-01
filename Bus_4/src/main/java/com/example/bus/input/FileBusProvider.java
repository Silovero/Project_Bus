package com.example.bus.input;

import com.example.bus.Bus;
import com.example.bus.ValidationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileBusProvider implements BusArrayProvider {
    private final Path path;

    public FileBusProvider(Path path) {
        this.path = path;
    }

    @Override
    public Bus[] provide(int length) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<Bus> buses = new ArrayList<>();
        for (String line : lines) {
            if (line.isBlank()) continue;
            buses.add(parseLine(line));
            if (buses.size() == length) break;
        }
        if (buses.size() < length) {
            throw new IOException("В файле недостаточно записей: запрошено " + length
                    + ", найдено " + buses.size());
        }
        return buses.toArray(Bus[]::new);
    }

    private Bus parseLine(String line) {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new ValidationException(
                    "Неверный формат строки: '" + line + "'. Ожидается: номер;модель;пробег");
        }
        try {
            int mileage = Integer.parseInt(parts[2].trim());
            return new Bus.Builder()
                    .setNumber(parts[0].trim())
                    .setModel(parts[1].trim())
                    .setMileage(mileage)
                    .build();
        } catch (NumberFormatException e) {
            throw new ValidationException("Неверное число в строке: '" + line + "'");
        }
    }
}
