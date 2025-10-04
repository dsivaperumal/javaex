package examples;

public class classes {
 private String name; // private 
int age;
void display(){
    System.out.println(name);
    System.out.println(age);
}
void setValue(String str,int num){  // setValue fn is used to set or delete the data for the private access 
    name=str;
    age =num;
}
String getValue(){ // to get the values from the classes
  return name;
}

}

 class  Exmain {
 public static void main(String[] args) {
    classes sp =new classes();// creating object
    sp.setValue("hidsp", 777);
    sp.display();
    String std=sp.getValue();
    System.out.println(std+" is the siva perumal");
        
    
 }
    
}
   
    

