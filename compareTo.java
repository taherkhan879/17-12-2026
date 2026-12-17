import java.util.Collections;
import java.util.ArrayList;
class Student implements Comparable <Student> {
    int id;
    String name;
    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
    @Override
    public int compareTo(Student other){
        return Integer.compare(this.id,other.id);
    }
    @Override
    public String toString(){
        return this.id+" "+this.name;
    }
    public static void main(String[] args) {
        ArrayList<Student> names=new ArrayList<>();
        names.add(new Student(1,"Taher"));
        names.add(new Student(2,"Khan"));
        names.add(new Student(3,"Basha"));
        names.add(new Student(4,"Arif"));
        System.out.println(names);
        Collections.sort(names);
        System.out.println(names);
    }
}
