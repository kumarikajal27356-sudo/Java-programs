import java.util.Scanner;

public class Stringjava {
    public static void main(String[] args) {
        System.out.println("enter  a  number for day");
        Scanner sc =new Scanner(System.in);
        char  day= sc.nextLine().charAt(0);
        switch (day) {
            case 'm' :
                System.out.println("monday");
                 break;
                 case 't':
                 System.out.println("tuesday");
                 break;
                 case 'w':
                 System.out.println("wednesday");
                 break;
                 case 'T':
                 System.out.println("thrusday");
                 break;
                 case 'f':
                 System.out.println("friday");
                 break;
                  case 's' :
                System.out.println("saturday");
                 break;
                 case 'S':
                 System.out.println("sunday");
                 break;
                 default:
                    System.out.println("invalid week");

            

            
        }




    }
}