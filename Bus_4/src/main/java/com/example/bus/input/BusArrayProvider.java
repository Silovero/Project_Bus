package com.example.bus.input;

import com.example.bus.Bus;
import java.io.IOException;

public interface BusArrayProvider {
    Bus[] provide(int length) throws IOException;
}