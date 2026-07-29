package myfolder;
 class employee{
    void salary(){
        System.out.println("salary=6000");
    }
    
 }
 class hr extends employee{
  void bonus(){
    System.out.println("bonus=2000");
  }
 }
public class Singleinheritance {
   public static void main(String[] args) {
    hr obj=new hr();
    obj.bonus();
    obj.salary();
   } 
}
