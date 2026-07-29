package DSA;

import java.util.Scanner;

public class Fourdigit {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in) ;
       double r=sc.nextDouble();  
       if(r>999 && r<10000){
        System.out.println("it is four digit number");
       }
        else{
            System.out.println("it is not four digit number");
        
       }
    }
}
