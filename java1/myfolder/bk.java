import java.util.Scanner;

public class bk {
    float balance;
   static int pin=1234;
    public static void main(String[] args) {   
   Scanner sc =new Scanner(System.in) ;
       int enterpin=sc.nextInt();  
       if(pin==enterpin){
        menu();
       }
        else{
            System.out.println("invalid pin");
        }
    
       }
    
       public static  void menu(){
        System.out.println("choose option");
           System.out.println(" 1.withdraw money");
           System.out.println(" 2.deposite money");
           System.out.println(" 3.check balance");
           System.out.println(" 4.exit");
        
           Scanner sc = new Scanner(System.in);
           int option = sc.nextInt();
           if(option==1){
            checkbalance();
           }
           else if(option==2){
            withdrawmoney();
           }
           else if(option==3){
            depositemoney();
           }
           else if(option==4){
            System.out.println("exit");
           }
           public static void checkbalance(){
            System.out.println("balance"+  balance);
            menu();
           }
           
           public static void withdrawmoney(){
               Scanner sc = new Scanner(System.in);
               int amount = sc.nextInt();
               if(amount>=balance){
                System.out.println("insufficent balance");
               }
               else{
                balance=balance-amount ;
                System.out.println(balance);
                menu();
               }
               
       public static void depositemoney() {
           Scanner sc = new Scanner(System.in);
           int amount = sc.nextInt();
             balance=balance + amount;
             System.out.println("balance");
            menu();
           }

       }
    }
}
    


