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
    public void shouldSetCurrentStationWithDefoultCountStation(int currentStation, int expected) {
        Radio radio = new Radio();

        radio.setCurrentStation(currentStation);

        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "17,17",
            "-1,0",
            "0,0",
            "1,1",
            "28,28",
            "29,29",
            "30,0"
    })
    public void shouldSetCurrentStation(int currentStation, int expected) {
        Radio radio = new Radio(30);

        radio.setCurrentStation(currentStation);

        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToNextStationIfCurrentIsNotDefoultMax() {
        Radio radio = new Radio();
        radio.setCurrentStation(7);

        radio.setToNextStation();

        int expected = 8;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToNextStationIfCurrentIsNotMax() {
        Radio radio = new Radio(28);
        radio.setCurrentStation(15);

        radio.setToNextStation();

        int expected = 16;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToNextStationIfCurrentIsDefoultMax() {
        Radio radio = new Radio();
        radio.setCurrentStation(radio.getMaxStation());

        radio.setToNextStation();

        int expected = radio.getMinStation();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToNextStationIfCurrentIsMax() {
        Radio radio = new Radio(55);
        radio.setCurrentStation(radio.getMaxStation());

        radio.setToNextStation();

        int expected = radio.getMinStation();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToPrevStationIfCurrentIsNotMin() {
        Radio radio = new Radio();
        radio.setCurrentStation(6);

        radio.setToPrevStation();

        int expected = 5;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToPrevStationIfCurrentIsMinWithDefoultCountStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(radio.getMinStation());

        radio.setToPrevStation();

        int expected = radio.getMaxStation();
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setToPrevStationIfCurrentIsMin() {
        Radio radio = new Radio(47);
        radio.setCurrentStation(radio.getMinStation());

        radio.setToPrevStation();

        int expected = radio.getMaxStation();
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