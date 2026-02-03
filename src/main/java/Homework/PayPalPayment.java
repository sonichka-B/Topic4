package Homework;

public class PayPalPayment implements PaymentMethod{
    @Override
    public String name(){
        return "PayPal Payment";
    }
    @Override
    public boolean pay(int amount) {
        if (amount < 10) {
            System.out.println("Amount too low for PayPal Payment.");
            return false;
        }
        System.out.println("Paid " + amount + " using PayPal Payment.");
        return true;
    }
}
