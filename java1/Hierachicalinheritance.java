  class A{
  public void print(){
    System.out.println("class A");
  }
  }

  class B extends A{
    public void printB(){
        System.out.println("class B");
    }
  }


  class c extends A {
      public void printB() {
          System.out.println("class c");
      }
  }

public class Hierachicalinheritance {
   public static void main(String[] args) {
    B obj =new B();
    c obj1= new c();
  obj.print();
  obj1.print();
    
   } 
}
