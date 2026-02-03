package Practice;

public class B extends A{
    @Override
    void process(Object o){
        System.out.println("B:Object");
    }

    void process(String s){
        System.out.println("B:String");
    }
}
