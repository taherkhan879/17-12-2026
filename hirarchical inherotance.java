class Animal {
    void eat() {
        System.out.println("eating...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("barking...");
    }
}
class cat extends Animal{
    void weeep(){
        System.out.println("Weepkknggggggggg");
    }
}

public class Main {
    public static void main(String args[]) {
        Dog d = new Dog();
        d.bark();
        d.eat();
        cat p=new cat();
   
        p.weeep();
        p.eat();
    }
}
