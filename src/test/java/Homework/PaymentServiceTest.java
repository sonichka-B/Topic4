package Homework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {
    PaymentService s;
    @BeforeEach
    void setUp() {
        s = new PaymentService();
    }
    @Test
    void process() {
        assertEquals(true, s.process(new CardPayment(), 30000));
        assertEquals(true, s.process(30000, new CryptoPayment()));
    }
}