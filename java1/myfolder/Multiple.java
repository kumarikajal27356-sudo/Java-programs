package myfolder;
  
class A{
 public void Animal(){
    String color="black";
    System.out.println("animal eat");
  }
}
  class B extends A{
  public void dog(){           
    
      super.Animal();
     String color="blue";
    }
  }


public class Multiple {
   public static void main(String[] args) {
      B b1 = new B();
      b1.dog();
   } 
}
