package com.example.bus.sort;

import com.example.bus.Bus;
import java.util.Comparator;

public final class SortUtils {
    private SortUtils() {}

    public static void insertionSort(Bus[] buses, Comparator<Bus> comparator) {
        for (int i = 1; i < buses.length; i++) {
            Bus key = buses[i];
            int j = i - 1;
            while (j >= 0 && comparator.compare(buses[j], key) > 0) {
                buses[j + 1] = buses[j];
                j--;
            }
            buses[j + 1] = key;
        }
    }
}