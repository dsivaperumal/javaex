package examples;

public class animal{
    int Nolegs=4;

    void eating(){
        System.out.println("i am eating");
    }
    void walking(){
        System.out.println("i am walking");
    }
}


class  Dog extends animal{

    int Nolegs=5;
    boolean canBark=true;
    // override method(method overriding)
    void  eating(){
        System.out.println("Dog is eating");
    }


}
class cat extends animal{
    boolean meow =true;
    // override field
    int Nolegs=2;
}

class main{
    public static void main(String[] args) {
        Dog obj = new Dog();
        System.out.println(obj.Nolegs);
        obj.eating();
        obj.walking();
    }
}
