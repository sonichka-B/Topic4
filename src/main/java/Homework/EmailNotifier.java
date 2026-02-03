package Homework;

public class EmailNotifier extends BaseNotifier{
    @Override
    void notifyUser(String msg) {
        System.out.println("Email Notifier: " + msg);
    }
}
