import java.util.*;

public class mysecond{
    public static void main(String[] args) {
         int secondletter = returntype();
         int thirdletter = returntype();
          int sum = secondletter+thirdletter;
          System.out.println("sum the number"+sum);
    }
    public static int returntype(){
     Scanner sc = new Scanner(System.in);
     int a = sc.nextInt();
     return a;

    }
}