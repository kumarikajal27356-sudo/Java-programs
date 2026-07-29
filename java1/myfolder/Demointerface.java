package myfolder;
  

interface car {
  public void start();

    
}
class ElectricCar implements car{
   public void start(){
    System.out.println("car start");
   }
}
class Nanocar implements car{
    public void start(){
        System.out.println("dieselcar start");
    }
}

public class Demointerface {
    public static void main(String[] args) {
      car car1=new ElectricCar() ;
      car car2=new Nanocar();
        car1 .start();
        car2.start();
       
    }
}
