package Homework;

public interface PaymentMethod {
    String name();
    boolean pay(int amount);
}
