 import java.util.*;
public class fun{
    public static void main(String[] args) {
      System.out.println(sum(3,5));
      System.out.println(sum(4,7));
      System.out.println(sum(4,5));

         }
       public static int sum(int first,int second){
        System.out.println("first number receiver="+first);
        System.out.println("second number receiver=" + second);

        int sum =first+second;
        return sum;
       }  
    }
