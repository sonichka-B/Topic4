package Homework;

public class CardPayment implements PaymentMethod{
    @Override
    public String name() {
        return "Card Payment";
    }

    @Override
    public boolean pay(int amount) {
        if(amount > 50000 || amount <= 0) {
            throw new IllegalArgumentException("Invalid amount for Card Payment.");
        }
        System.out.println("Paid " + amount + " using Card Payment.");
        return true;
    }
    public void refund(int amount) {
        System.out.println("Refunded " + amount + " to Card Payment.");
    }

}
