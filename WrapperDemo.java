import java.util.Scanner;
public class WrapperDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        //Autoboxing
        int x=10;
        Integer y=x;

        //Unboxing
        int z=y;

        System.out.println("Enter a number");
        String num=sc.next();

        int number=Integer.parseInt(num);

        System.out.println("Autoboxing:");
        System.out.println(x);
        System.out.println(y);

        System.out.println("Unboxing:");
        System.out.println(z);

        System.out.println(number);

        sc.close();
    }
    
}
