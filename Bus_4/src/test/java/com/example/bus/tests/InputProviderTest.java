package com.example.bus.tests;

import com.example.bus.Bus;
import com.example.bus.input.FileBusProvider;
import com.example.bus.input.RandomBusProvider;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public final class InputProviderTest {
    private InputProviderTest() {}

    public static void runAll() {
        TestSupport.run("RandomBusProvider генерирует нужное количество", () -> {
            Bus[] buses = new RandomBusProvider(new Random(42)).provide(10);
            TestSupport.assertEquals(10, buses.length);
            for (Bus bus : buses) {
                TestSupport.assertTrue(bus != null);
            }
        });

        TestSupport.run("RandomBusProvider детерминирован при одном seed", () -> {
            Bus[] a = new RandomBusProvider(new Random(42)).provide(3);
            Bus[] b = new RandomBusProvider(new Random(42)).provide(3);
            for (int i = 0; i < a.length; i++) {
                TestSupport.assertEquals(a[i], b[i]);
            }
        });

        TestSupport.run("FileBusProvider читает валидный файл", () -> {
            Path file = Files.createTempFile("buses", ".csv");
            try {
                Files.writeString(file,
                        "1234AB;MAZ-103;1000\n5678CD;Volvo-9500;2000\n");
                Bus[] buses = new FileBusProvider(file).provide(2);
                TestSupport.assertEquals(2, buses.length);
                TestSupport.assertEquals("1234AB", buses[0].getNumber());
                TestSupport.assertEquals("Volvo-9500", buses[1].getModel());
            } finally {
                Files.deleteIfExists(file);
            }
        });

        TestSupport.run("FileBusProvider ругается при недостатке записей", () -> {
            Path file = Files.createTempFile("buses", ".csv");
            try {
                Files.writeString(file, "1234AB;MAZ-103;1000\n");
                TestSupport.assertThrows(IOException.class,
                        () -> new FileBusProvider(file).provide(5));
            } finally {
                Files.deleteIfExists(file);
            }
        });
    }
}