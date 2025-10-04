package examples;

public class constructor {

constructor(int a,int b){
    System.out.println("this is a constuctor");
   
  System.out.println(a+b);

}
    
}
class sample{
    public static void main(String[] args) {
        constructor con1=new constructor(75,89);
         constructor con2=new constructor(70,99);
          constructor con3=new constructor(55,29);
    }
}
