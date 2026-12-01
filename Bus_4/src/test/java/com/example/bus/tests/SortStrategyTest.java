package com.example.bus.tests;

import com.example.bus.Bus;
import com.example.bus.sort.SortByMileageStrategy;
import com.example.bus.sort.SortByModelStrategy;
import com.example.bus.sort.SortByNumberStrategy;

public final class SortStrategyTest {
    private SortStrategyTest() {}

    public static void runAll() {
        TestSupport.run("Сортировка по номеру", () -> {
            Bus[] buses = {
                    bus("9999AB", "MAZ", 100),
                    bus("1111AB", "MAZ", 200),
                    bus("5555AB", "MAZ", 50)
            };
            new SortByNumberStrategy().sort(buses);
            TestSupport.assertEquals("1111AB", buses[0].getNumber());
            TestSupport.assertEquals("5555AB", buses[1].getNumber());
            TestSupport.assertEquals("9999AB", buses[2].getNumber());
        });

        TestSupport.run("Сортировка по модели", () -> {
            Bus[] buses = {
                    bus("1111AB", "Volvo", 100),
                    bus("2222AB", "MAZ", 100),
                    bus("3333AB", "Ikarus", 100)
            };
            new SortByModelStrategy().sort(buses);
            TestSupport.assertEquals("Ikarus", buses[0].getModel());
            TestSupport.assertEquals("MAZ", buses[1].getModel());
            TestSupport.assertEquals("Volvo", buses[2].getModel());
        });

        TestSupport.run("Сортировка по пробегу", () -> {
            Bus[] buses = {
                    bus("1111AB", "MAZ", 500),
                    bus("2222AB", "MAZ", 100),
                    bus("3333AB", "MAZ", 300)
            };
            new SortByMileageStrategy().sort(buses);
            TestSupport.assertEquals(100, buses[0].getMileage());
            TestSupport.assertEquals(300, buses[1].getMileage());
            TestSupport.assertEquals(500, buses[2].getMileage());
        });

        TestSupport.run("Сортировка пустого массива", () -> {
            Bus[] buses = {};
            new SortByNumberStrategy().sort(buses);
            TestSupport.assertEquals(0, buses.length);
        });

        TestSupport.run("Сортировка одного элемента", () -> {
            Bus[] buses = { bus("1234AB", "MAZ", 100) };
            new SortByMileageStrategy().sort(buses);
            TestSupport.assertEquals("1234AB", buses[0].getNumber());
        });

        TestSupport.run("Сортировка уже отсортированного массива", () -> {
            Bus[] buses = {
                    bus("1111AB", "MAZ", 100),
                    bus("2222AB", "MAZ", 200),
                    bus("3333AB", "MAZ", 300)
            };
            new SortByMileageStrategy().sort(buses);
            TestSupport.assertEquals(100, buses[0].getMileage());
            TestSupport.assertEquals(200, buses[1].getMileage());
            TestSupport.assertEquals(300, buses[2].getMileage());
        });
    }

    private static Bus bus(String number, String model, int mileage) {
        return new Bus.Builder().setNumber(number).setModel(model).setMileage(mileage).build();
    }
}