package DSA;

import java.util.Scanner;

public class divsible {
    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in) ;
       double r=sc.nextDouble(); 
       if(r%5==0){
        System.out.println("it is divisble by 5");
       }  
       else if(r%3==0){
        System.out.println("it is divisble by 3");

       }
       else if(r%5==0 && r%3==0){
        System.out.println("it is divisble by both");
       }
       else{
        System.out.println("it is not divisble by 5 and 3");
       }
     
    }
}
