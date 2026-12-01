package com.example.bus.sort;

import com.example.bus.Bus;
import java.util.Comparator;

public class SortByNumberStrategy implements SortStrategy {
    private static final Comparator<Bus> COMPARATOR = Comparator.comparing(Bus::getNumber);

    @Override
    public void sort(Bus[] buses) {
        SortUtils.insertionSort(buses, COMPARATOR);
    }

    @Override
    public String getName() {
        return "по номеру";
    }
}