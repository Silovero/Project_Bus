package com.example.bus.tests;

import com.example.bus.Bus;
import com.example.bus.ValidationException;

public final class BusBuilderTest {
    private BusBuilderTest() {}

    public static void runAll() {
        TestSupport.run("Builder создаёт валидный автобус", () -> {
            Bus bus = new Bus.Builder()
                    .setNumber("1234AB").setModel("MAZ-103").setMileage(100).build();
            TestSupport.assertEquals("1234AB", bus.getNumber());
            TestSupport.assertEquals("MAZ-103", bus.getModel());
            TestSupport.assertEquals(100, bus.getMileage());
        });

        TestSupport.run("Builder отклоняет некорректный номер", () ->
                TestSupport.assertThrows(ValidationException.class, () ->
                        new Bus.Builder().setNumber("bad").setModel("MAZ").setMileage(0).build()));

        TestSupport.run("Builder отклоняет null-номер", () ->
                TestSupport.assertThrows(ValidationException.class, () ->
                        new Bus.Builder().setModel("MAZ").setMileage(0).build()));

        TestSupport.run("Builder отклоняет отрицательный пробег", () ->
                TestSupport.assertThrows(ValidationException.class, () ->
                        new Bus.Builder().setNumber("1234AB").setModel("MAZ").setMileage(-1).build()));

        TestSupport.run("Builder отклоняет пустую модель", () ->
                TestSupport.assertThrows(ValidationException.class, () ->
                        new Bus.Builder().setNumber("1234AB").setModel("").setMileage(0).build()));

        TestSupport.run("equals/hashCode работают", () -> {
            Bus a = new Bus.Builder().setNumber("1234AB").setModel("MAZ").setMileage(1).build();
            Bus b = new Bus.Builder().setNumber("1234AB").setModel("MAZ").setMileage(1).build();
            TestSupport.assertTrue(a.equals(b));
            TestSupport.assertEquals(a.hashCode(), b.hashCode());
        });
    }
}