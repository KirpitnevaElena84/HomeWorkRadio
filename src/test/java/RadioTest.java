package com.smart.home;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    @Test
    void next_wrapsAround() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(9);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void prev_wrapsAround() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(0);
        radio.prev();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void volumeClampsAt100() {
        Radio radio = new Radio();
        for (int i = 0; i < 200; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void volumeClampsAt0() {
        Radio radio = new Radio();
        // сначала поднимем громкость
        for (int i = 0; i < 100; i++) radio.increaseVolume();

        for (int i = 0; i < 200; i++) {
            radio.decreaseVolume();
        }
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void defaultConstructor_uses10Stations() {
        Radio radio = new Radio();
        assertEquals(10, radio.getMaxStations());
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void customStations_respectsRange() {
        Radio radio = new Radio(30);
        assertEquals(30, radio.getMaxStations());
        radio.setCurrentStation(29);
        assertEquals(29, radio.getCurrentStation());

        radio.setCurrentStation(30); // вне диапазона
        assertEquals(29, radio.getCurrentStation()); // не должно измениться
    }

    @Test
    void invalidStationsCount_throws() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new Radio(0);
        });
        assertTrue(e.getMessage().contains("Количество станций"));
    }
}
