public class student {
      String name ;
      int roll;
      double percent;
      public static void fun(student x){
        System.out.println(x.name);
      }
    public static void main(String[] args) {
        student k=new student();
        k.name="vishal";
        k.roll=76;
       k. percent=67.7;
       fun(k);
        
    }
}
