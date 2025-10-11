package ru.netology.radio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class RadioTest {

    @ParameterizedTest
    @CsvSource({
            "5,5",
            "-1,0",
            "0,0",
            "1,1",
            "8,8",
            "9,9",
            "10,0"
    })
    public void shouldSetCurrentStation(int currentStation, int expected) {
        Radio radio = new Radio();

        radio.setCurrentStation(currentStation);

        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToNextStationIfCurrentIsNot9() {
        Radio radio = new Radio();
        radio.setCurrentStation(7);

        radio.setToNextStation();

        int expected = 8;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToNextStationIfCurrentIs9() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);

        radio.setToNextStation();

        int expected = 0;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToPrevStationIfCurrentIsNot0() {
        Radio radio = new Radio();
        radio.setCurrentStation(6);

        radio.setToPrevStation();

        int expected = 5;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToPrevStationIfCurrentIs0() {
        Radio radio = new Radio();
        radio.setCurrentStation(0);

        radio.setToPrevStation();

        int expected = 9;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "56,57",
            "99,100",
            "100,100",
            "101,100"
    })
    public void increaseVolume(int currentVolume, int expected) {
        Radio radio = new Radio();
        radio.setCurrentVolume(currentVolume);

        radio.increaseVolume();

        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "56,55",
            "1,0",
            "0,0",
            "-1,0"
    })
    public void decreaseVolume(int currentVolume, int expected) {
        Radio radio = new Radio();
        radio.setCurrentVolume(currentVolume);

        radio.decreaseVolume();

        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }
}