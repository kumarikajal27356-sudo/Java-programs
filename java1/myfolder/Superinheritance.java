package myfolder;
   class A{
    public void kajal(){
        System.out.println("eating");
    }
   }

class B extends A{
    public void vishal(){
        System.out.println("i am not eating");
        
    }
}






public class Superinheritance {
    public static void main(String[] args) {
         B eat=new B();
         eat.vishal();
         
    }
}
