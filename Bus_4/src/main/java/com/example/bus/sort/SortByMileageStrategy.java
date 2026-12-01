package com.example.bus.sort;

import com.example.bus.Bus;
import java.util.Comparator;

public class SortByMileageStrategy implements SortStrategy {
    private static final Comparator<Bus> COMPARATOR = Comparator.comparingInt(Bus::getMileage);

    @Override
    public void sort(Bus[] buses) {
        SortUtils.insertionSort(buses, COMPARATOR);
    }

    @Override
    public String getName() {
        return "по пробегу";
    }
}