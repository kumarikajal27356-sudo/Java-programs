import java.util.Scanner;

public class Age {
    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      System.out.println("Enter your age");
        int age = sc.nextInt(); 
        System.out.println("my age is"+age);
        System.out.println(); 
        System.out.println("Enter your name ");
        int name = sc.next().charAt(0);;
        System.out.println("your name"+name);
        System.out.println("Enter your loan requirement");
        int loan = sc.nextDouble();
        System.out.println("your loan requirement"+loan);

    }
}
