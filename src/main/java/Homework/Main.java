package Homework;

public class Main {
    public static void main(String[] args) {
        PaymentMethod cardPayment = new CardPayment();
        PaymentMethod payPalPayment = new PayPalPayment();
        PaymentMethod cryptoPayment = new CryptoPayment();

        System.out.println("Using " + cardPayment.name());
        cardPayment.pay(30000);
        cardPayment.pay(60000);

        System.out.println("\nUsing " + payPalPayment.name());
        payPalPayment.pay(5);
        payPalPayment.pay(20);

        System.out.println("\nUsing " + cryptoPayment.name());
        cryptoPayment.pay(12);
        cryptoPayment.pay(15);
    }
}
