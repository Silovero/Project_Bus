package com.example.bus.input;

import com.example.bus.Bus;
import java.util.Random;

public class RandomBusProvider implements BusArrayProvider {
    private static final String[] MODELS = {
            "Ikarus", "LiAZ", "MAZ", "PAZ", "Volvo", "Scania", "MAN"
    };
    private static final int MAX_MILEAGE = 500_000;

    private final Random random;

    public RandomBusProvider() {
        this(new Random());
    }

    public RandomBusProvider(Random random) {
        this.random = random;
    }

    @Override
    public Bus[] provide(int length) {
        Bus[] buses = new Bus[length];
        for (int i = 0; i < length; i++) {
            buses[i] = generateRandomBus();
        }
        return buses;
    }

    private Bus generateRandomBus() {
        String number = String.format("%04d%c%c",
                random.nextInt(10_000),
                (char) ('A' + random.nextInt(26)),
                (char) ('A' + random.nextInt(26)));
        String model = MODELS[random.nextInt(MODELS.length)] + "-" + (100 + random.nextInt(900));
        int mileage = random.nextInt(MAX_MILEAGE + 1);
        return new Bus.Builder()
                .setNumber(number)
                .setModel(model)
                .setMileage(mileage)
                .build();
    }
}