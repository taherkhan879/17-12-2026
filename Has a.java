class Address{
    String city;
    String state;

public Address(String city,String state){
    this.city=city;
    this.state=state;

}
}
class Emp{
    int id;
    String name;
    Address address;
    public Emp(int id ,String name,Address adress){
        this.id =id;
        this.name=name;this.address=adress;
        
        
    }
    void display(){
        System.out.println(id+ "  "+name);
        System.out.println(address.city+"  "+address.state);
        }
}
 public class Main {
    public static void main(String[] args) {
        Address a1=new Address("Channai","TailAndu");
        Address a2=new Address("mubai","Maharasta");
        Emp e1 =new Emp(111,"taher",a1);
        Emp e2=new Emp(222,"Khan",a2);
        e1.display();
        e2.display();
   
    
       
    }
}
