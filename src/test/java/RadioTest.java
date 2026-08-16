package com.smart.home;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    @Test
    void next_from_8_should_be_9() {
        Radio radio = new Radio();
        radio.setCurrentStation(8);
        radio.next();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void next_from_9_should_wrap_to_0() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void prev_from_1_should_be_0() {
        Radio radio = new Radio();
        radio.setCurrentStation(1);
        radio.prev();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void prev_from_0_should_wrap_to_9() {
        Radio radio = new Radio();
        radio.setCurrentStation(0);
        radio.prev();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void setCurrentStation_valid_values() {
        Radio radio = new Radio();
        radio.setCurrentStation(3);
        assertEquals(3, radio.getCurrentStation());
        radio.setCurrentStation(0);
        assertEquals(0, radio.getCurrentStation());
        radio.setCurrentStation(9);
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void setCurrentStation_invalid_values_should_not_change() {
        Radio radio = new Radio();
        int before = radio.getCurrentStation();
        radio.setCurrentStation(-1);
        assertEquals(before, radio.getCurrentStation());
        radio.setCurrentStation(10);
        assertEquals(before, radio.getCurrentStation());
    }

    @Test
    void increaseVolume_within_range() {
        Radio radio = new Radio();
        radio.increaseVolume();
        assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    void increaseVolume_at_100_should_stay_100() {
        Radio radio = new Radio();
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getCurrentVolume());
        radio.increaseVolume(); // ещё раз
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolume_within_range() {
        Radio radio = new Radio();
        radio.setCurrentVolume(10);
        radio.decreaseVolume();
        assertEquals(9, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolume_at_0_should_stay_0() {
        Radio radio = new Radio();
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void setCurrentVolume_invalid_values_should_not_change() {
        Radio radio = new Radio();
        int before = radio.getCurrentVolume();
        radio.setCurrentVolume(-1);
        assertEquals(before, radio.getCurrentVolume(), "Volume should not change on -1");
        radio.setCurrentVolume(101);
        assertEquals(before, radio.getCurrentVolume(), "Volume should not change on 101");
    }

    @Test
    void volume_edge_cases_combined() {
        Radio radio = new Radio();

        // Поднимаем до максимума
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getCurrentVolume());

        // Пытаемся поднять выше — не должно меняться
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume());

        // Уменьшаем на 1
        radio.decreaseVolume();
        assertEquals(99, radio.getCurrentVolume());
    }
}
