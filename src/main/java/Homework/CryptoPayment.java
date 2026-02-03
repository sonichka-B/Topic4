package Homework;

public class CryptoPayment implements PaymentMethod{
    @Override
    public String name() {
        return "Crypto Payment";
    }

    @Override
    public boolean pay(int amount) {
        if(amount%5 != 0) {
            System.out.println("Invalid amount for Crypto Payment.");
            return false;
        }
        System.out.println("Paid " + amount + " using Crypto Payment.");
        return true;
    }
}
