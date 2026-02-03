package Homework;

public class CardPayment implements PaymentMethod{
    @Override
    public String name() {
        return "Card Payment";
    }

    @Override
    public boolean pay(int amount) {
        if(amount > 50000) {
            System.out.println("Invalid amount for Card Payment.");
            return false;
        }
        System.out.println("Paid " + amount + " using Card Payment.");
        return true;
    }
    public void refund(int amount) {
        System.out.println("Refunded " + amount + " to Card Payment.");
    }
}
