
import java.util.Scanner;

public class bank {
    float balance;
    int pin =1234;
    public static void main(String[] args) {
        
    }
    public void checkpin(){
      Scanner sc =new Scanner(System.in) ;
       int enterpin=sc.nextInt();  
       if(enterpin==pin) {
        menu();
       }
    }
       public menu () {
       System.out.println(" 1.withdraw money");
       System.out.println(" 2.deposite money");
       System.out.println(" 3.check balance");
       System.out.println(" 4.exit");
       
       

    }
}


