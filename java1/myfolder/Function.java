package myfolder;

public class Function {
    String name;
    int roll;


    public void flag(){
        System.out.println(name);
      bruno();
    }
    public void bruno(){
System.out.println("kumari");
    }
    public static void main(String[] args) {
        Function std1=new Function();
        std1.name="kajal";
        std1.roll=123;
    
        std1.flag();
        
    }
}
