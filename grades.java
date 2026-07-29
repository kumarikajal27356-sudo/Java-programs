import java.util.*;
public class grades {
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int percentage = sc.nextInt();
    if(percentage>90 ){
        System.out.println("A grade");
    }
    else if(percentage>75 && percentage<90){
        System.out.println("B grade");
    }
    else if(percentage>60 && percentage<75){
        System.out.println("C grade");
    }
    else if(percentage>30&& percentage<60){
        System.out.println("D grade");
    }
    else{
        System.out.println("fail");
    }
   } 
}
