import java.util.*;
public class leapyear {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a = sc.nextInt();
        if(a%4 && a%400||a%100){
            System.out.println("leap year");
        }
        else{
            System.out.println("not leap year");
        }
    }
}
