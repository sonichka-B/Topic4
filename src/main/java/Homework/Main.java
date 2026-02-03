package Homework;

public class Main {
    public static void main(String[] args) {
       System.out.println("=== PaymentService Demo ===");
        PaymentMethod cardPayment = new CardPayment();
        PaymentMethod payPalPayment = new PayPalPayment();
        PaymentMethod cryptoPayment = new CryptoPayment();

        System.out.println("Using " + cardPayment.name());
        cardPayment.pay(30000);
        cardPayment.pay(60000);
        if(cardPayment instanceof CardPayment c) {
            c.refund(10000);
        }else System.out.println("It`s not a CardPayment instance.");

        System.out.println("\nUsing " + payPalPayment.name());
        payPalPayment.pay(5);
        payPalPayment.pay(20);
        if(payPalPayment instanceof CardPayment c) {
            c.refund(10000);
        }else System.out.println("It`s not a CardPayment instance.");

        System.out.println("\nUsing " + cryptoPayment.name());
        cryptoPayment.pay(12);
        cryptoPayment.pay(15);
        if(cryptoPayment instanceof CardPayment c) {
            c.refund(10000);
        }else System.out.println("It`s not a CardPayment instance.");

        System.out.println("=== Notifier Demo ===");
        BaseNotifier n = new EmailNotifier();
        n.notifyUser("Hello");
    }
}
