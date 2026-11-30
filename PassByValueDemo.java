import java.util.*;

class Student{
    int marks;

    Student(int marks){
        this.marks=marks;
    }

    //Primitive
    static void changePrimitve(int a){
        a=50;
    }

    //Object
    static void changeObject(Student v){
        v.marks=80;
    }
}
public class PassByValueDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Student s=new Student(10);

        System.out.println("Before method call:"+s.marks);
        Student.changePrimitve(s.marks);
        System.out.println("After method call:"+s.marks);


        System.out.println("Before method call:"+s.marks);
        System.out.println("After method call:");
        Student.changeObject(s);
        System.out.println(s.marks);

        sc.close();
    }
    
}
