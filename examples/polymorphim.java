package examples;


class addterm{
   void add(int a,int b){
      System.out.println(a+b);
   }
   void add(int a,int b,int c){
      System.out.println(a+b+c);
   }
}


public class polymorphim {
   public static void main(String[] args) {
       addterm sp=new addterm();
       sp.add(5, 10);
       sp.add(4, 30, 789);
   } 
}
