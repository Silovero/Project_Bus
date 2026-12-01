package com.example.bus.tests;

public final class TestRunner {
    private TestRunner() {}

    public static void main(String[] args) {
        BusBuilderTest.runAll();
        SortStrategyTest.runAll();
        InputProviderTest.runAll();
        TestSupport.printSummary();
        if (TestSupport.getFailed() > 0) {
            System.exit(1);
        }
    }
}