package Practice;

public class Main {

    public static void main(String[] args) {
//        Animal [] animals = {new Dog(), new Cat(), new Dog()};
//        for(Animal animal : animals) {
//            animal.speak();
//        }
//
//        A a = new B();
//        a.process("Hi");

        Animal a = new Dog();
        Animal b = new Cat();

        if(a instanceof Dog d){
            d.fetchStick();
        }else{
            System.out.println("Not a dog");
        }

        if(b instanceof Dog d){
            d.fetchStick();
        }else {
            System.out.println("Not a dog");
        }
    }
}
