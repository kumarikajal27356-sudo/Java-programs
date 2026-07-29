import java.util.*;

public class agegroup {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
        int age = sc.nextInt();
        if(age<13){
            System.out.println("child");
        }
        else if(age>20){
            System.out.println("teen");
        }
        else if(age<60){
            System.out.println("adult");
        }
        else if(age>60){
            System.out.println("senior");
        }
    }
}
