package DSA;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in) ;
       double n=sc.nextDouble();
       boolean flag=true;   
       for(int i=2;i<=n-1;i++){
        if(n%i==0){
           flag =true;
            break;
        }
        if(flag==true){
            System.out.println("prime number");
    break;
        }
        else {
            System.out.println("composite number");
    
        }
        }
    
        }
       }
    

