package com.example.bus.sort;

import com.example.bus.Bus;

public interface SortStrategy {
    void sort(Bus[] buses);
    String getName();
}