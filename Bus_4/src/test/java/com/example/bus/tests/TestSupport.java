package com.example.bus.tests;

import java.util.Objects;

public final class TestSupport {
    private static int passed = 0;
    private static int failed = 0;

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Exception;
    }

    private TestSupport() {}

    public static void run(String name, ThrowingRunnable test) {
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (AssertionError e) {
            failed++;
            System.out.println("[FAIL] " + name + ": " + e.getMessage());
        } catch (Exception e) {
            failed++;
            System.out.println("[ERROR] " + name + ": " + e);
        }
    }

    public static void assertEquals(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("expected=" + expected + " actual=" + actual);
        }
    }

    public static void assertTrue(boolean condition) {
        if (!condition) throw new AssertionError("condition is false");
    }

    public static void assertThrows(Class<? extends Throwable> type, ThrowingRunnable action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) return;
            throw new AssertionError("expected " + type.getSimpleName()
                    + " but got " + t.getClass().getSimpleName());
        }
        throw new AssertionError("expected " + type.getSimpleName() + " but nothing thrown");
    }

    public static void printSummary() {
        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }

    public static int getFailed() { return failed; }
}