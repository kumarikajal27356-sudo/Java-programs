 import java.util.*;
 public class Demo{
public static void main(String args[]){
    System.out.println("enter a number");
   Scanner sc= new Scanner(System.in);
    int num = sc.nextInt();
    int sum=0;
    int i=1;
while(i<=num){
    if(i%2==0){
    sum =sum+i;
    }
    i++;
}
System.out.println(sum);
}
}
 