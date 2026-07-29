import java.util.*;

public class myfirstfunction {
    public static void main(String[] args) {
       int an =readNumber();
       int bn =readNumber();
        int sum = an+bn;
        System.out.println("sum the number:"+sum);
    }
       public static int readNumber(){
        Scanner sc =new Scanner (System.in);
         System.out.println("enter first number:");
         int first = sc.nextInt();
         return first;
       }
    }
