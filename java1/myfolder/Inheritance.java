package myfolder;
 class vechile{
    double price;
    double mileage;
    String color;
 
   void kajal(){
System.out.println("price"+price);
System.out.println("mileage"+mileage);
System.out.println("color"+color);
   }
 }
 class car extends vechile{
    String ftype ;
    boolean sunroof;
    String brand;

 }



public class Inheritance {
  public static void main(String[] args) {
    car car1=new car();
    car1.color="red";
    car1.mileage=67;
    car1.brand="tata";
    car1.kajal();
  }  
}
