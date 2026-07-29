import java.util.Scanner;

public class Kk {
    public static void main(String[] args) {
        System.out.println("enter a day");
        Scanner s1 = new Scanner(System.in);
         int day = s1.nextInt();
        switch(day){
 case 1:
    System.out.println("Monday");
    break;
    case 2:
    System.out.println("Wednesday");
    break;
    case 3:
    System.out.println("thrusday");
    break;
    case 4:
    System.out.println("friday");
    break;
    case 5:
    System.out.println("saturday");
    break;
    case 6:
    System.out.println("sunday");
    break;
    default:
        System.out.println("invalid day");
        }
    }
}
