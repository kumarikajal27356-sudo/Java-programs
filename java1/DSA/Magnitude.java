package DSA;

import java.util.Scanner;

public class Magnitude {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in) ;
       int r=sc.nextInt(); 
       if((r*(-1))>69){
        System.out.println("it is not smaller than 69");
       }
       else{
        System.out.println("it is smaller than 69");
       }
    }
}
