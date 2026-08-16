package com.smart.home;

public class Radio {
    private int currentStation;
    private final int maxStations;
    private int currentVolume;

    public Radio() {
        this(10);
    }

    public Radio(int maxStations) {
        if (maxStations <= 0) {
            throw new IllegalArgumentException("Количество станций должно быть > 0");
        }
        this.maxStations = maxStations;
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    public void next() {
        if (currentStation == maxStations - 1) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prev() {
        if (currentStation == 0) {
            currentStation = maxStations - 1;
        } else {
            currentStation--;
        }
    }

    public void setCurrentStation(int station) {
        if (station >= 0 && station < maxStations) {
            this.currentStation = station;
        }
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public int getMaxStations() {
        return maxStations;
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume--;
        }
    }

    public int getCurrentVolume() {
        return currentVolume;
    }
}
