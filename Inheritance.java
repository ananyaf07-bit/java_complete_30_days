class Animal{
    String name;

    void eat(){
        System.out.println("Animal eats");
    }

    void sound(){
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barks");
    }

    @Override
    void sound(){
        System.out.println("Woof Woof");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.name="Roxy";
        System.out.println("Name:"+d.name);
        
        d.eat();
        d.bark();
        d.sound();
    }
    
}
