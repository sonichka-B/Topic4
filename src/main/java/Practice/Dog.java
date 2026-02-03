package Practice;

public class Dog extends Animal{
    @Override
    void speak() {
        System.out.println("Dog barks");
    }

    void fetchStick() {
        System.out.println("Dog fetches the stick");
    }
}
