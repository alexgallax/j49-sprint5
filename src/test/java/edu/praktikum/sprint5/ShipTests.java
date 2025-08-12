package edu.praktikum.sprint5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ShipTests {

    @Mock
    Sail sail;

    @Test
    public void maxSpeedTest() {
        Ship ship = new Ship(sail);

        Mockito.when(sail.getMaxPower()).thenReturn(12);

        assertEquals(48, ship.getMaxSpeed());
    }

    @ParameterizedTest
    @MethodSource("data")
    public void maxSpeedTestWithParams(int maxPower, int expectedResult) {
        Ship ship = new Ship(sail);

        Mockito.when(sail.getMaxPower()).thenReturn(maxPower);

        assertEquals(expectedResult, ship.getMaxSpeed());
    }

    public static Stream<Arguments> data() {
        return Stream.of(
                Arguments.of(12, 48),
                Arguments.of(3, 12)
        );
    }
}
