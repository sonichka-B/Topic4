package Homework;

public class PaymentService {
    boolean process(PaymentMethod method, int amount) {
        System.out.println("Processing " + method.name() + " for amount: " + amount);
        return method.pay(amount);
    }

    boolean process(int amount, PaymentMethod ... method) {
        for (PaymentMethod m : method) {
            System.out.println("Processing " + m.name() + " for amount: " + amount);
            if (m.pay(amount)) {
                return true;
            }
        }
        return false;
    }
}
