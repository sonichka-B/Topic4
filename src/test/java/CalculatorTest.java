import Practice.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    Calculator c;
    @BeforeEach
    void setUp() {
        c = new Calculator();
    }

    @Test
    void divedeCorectly(){
        assertEquals(5, c.divide(10,2));
        assertEquals(3, c.divide(9,3));
    }

    @Test
    void divideByZeroThrowsException(){
        assertThrows(IllegalArgumentException.class, () -> {
            c.divide(10,0);
        });
    }
}
