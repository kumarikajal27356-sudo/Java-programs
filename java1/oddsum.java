import java.util.Scanner;

public class oddsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int ld = 0;
        while (n != 0) {
            ld = n % 10;
            if(ld%2!=0)
            sum = sum + (n%10);
            n = n / 10;
        }
            System.out.println( sum);
        
    }
}
