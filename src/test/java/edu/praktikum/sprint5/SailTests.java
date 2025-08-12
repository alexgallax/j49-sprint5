package edu.praktikum.sprint5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class SailTests {

    @Test
    public void maxPowerTest() {
        Sail sail = new Sail(4);

        assertEquals(12, sail.getMaxPower());
    }
}
