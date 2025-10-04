package examples;

public class father{                                         // hybrid inheritance
    public static void main(String[] args) {
        father1 f1=new father1();
        System.out.println(f1.gender);
        f1.display();
        son s=new son();
        System.out.println(s.gender);
        s.display();
        daughter d= new daughter();
        System.out.println(d.gender);
        d.display();
        grandson gs=new grandson();
        System.out.println(gs.gender);
        gs.display();
        granddaughter gd=new granddaughter();
        System.out.println(gd.gender);
        gd.display();
        grandgranddaughter ggd =new grandgranddaughter();

        System.out.println(ggd.gender);
        ggd.display();

    }
}

class father1{
    char gender='M';
    void display(){
        System.out.println("parent class-> father to son and daughter");
    }
}
class son extends father1{                                                     // 1.hierarchical inheritance
    void display(){
        System.out.println("I am the son of my father");
    }
}

class daughter extends  father1{
    char gender ='F';
    void  display(){
        System.out.println("I am the daughter of my father");
    }
}

class grandson extends son{                                                   // 2.single inheritance
    void display(){
        System.out.println("i am the grandson of son");
    }
}

class granddaughter extends daughter{                                      //3.multilevel inheritance
    void display(){
        System.out.println("i am the granddaughter of daughter");
    }
}

class grandgranddaughter extends  granddaughter{
    void display(){
        System.out.println("i am the grandgranddaughter of granddaughter");
    }
}