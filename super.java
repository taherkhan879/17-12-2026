class Animal{
    String color="white";
    Animal(){
        System.out.println("constructoor method");
    }
    void eat(){
        System.out.println("eating....");
    }
}
class Dog extends Animal{
    String color="brown";
    Dog(){
        super();
        System.out.println("Dog constructor");
    }
    void display(){
        System.out.println(color);
        System.out.println(super.color);
    }
}
public class Main{
    public static void main(String args[]){
        Dog d= new Dog();
        d.display();
    }
}
