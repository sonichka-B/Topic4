package Homework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardPaymentTest {
    CardPayment c;

    @BeforeEach
    void setUp() {c = new CardPayment();}

    @Test
    void pay() {
        assertTrue(c.pay(30000));
    }

    @Test
    void payFalse(){
        assertThrows(IllegalArgumentException.class, () -> {c.pay(60000);});
        assertThrows(IllegalArgumentException.class, () -> {c.pay(-1000);});
    }
}