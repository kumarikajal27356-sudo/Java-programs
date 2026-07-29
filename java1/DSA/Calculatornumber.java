package DSA;

import java.util.Scanner;

public class Calculatornumber {
    public static void main(String[] args) {
         Scanner sc =new Scanner(System.in) ;
       int firstdigit=sc.nextInt(); 
       int secondigit=sc.nextInt();
      int a=firstdigit + secondigit ;
    
     int  b=firstdigit -secondigit; 
     
        int c=firstdigit * secondigit; 
        
     int  d=firstdigit /secondigit ;
       System.out.println("sum"+a);
       System.out.println("subtraction"+b);
       System.out.println("mul"+c);
       System.out.println("divison"+d);
 
    }
}
