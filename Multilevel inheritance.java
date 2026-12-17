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
class puppy extends Dog{
    void weeep(){
        System.out.println("Weepkknggggggggg");
    }
}

public class Main {
    public static void main(String args[]) {
        Dog d = new Dog();
        d.bark();
        d.eat();
        puppy p=new puppy();
        p.bark();
        p.weeep();
        p.eat();
    }
}
