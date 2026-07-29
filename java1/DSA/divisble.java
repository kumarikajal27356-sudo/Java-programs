package DSA;

import java.util.Scanner;

public class divisble {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in) ;
       int r=sc.nextInt(); 
       if(r%5==0 || r%3==0){
        System.out.println("it is divisble by 5 or 3");
       }
       else{
        System.out.println("it is  not divisble by 5 and 3");
       
       }
    }
}
