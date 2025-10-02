package examples;
public class recursive {
    public static void main(String[] args) {
        
        evenPrint(10);
    }

    public static void evenPrint(int n){
        
       //base case
        if(n== 0){
            
            System.out.println("this is the end"+" "+ n);
        }
        // recursive case
        else{
             System.out.println(n);
             evenPrint(n-1);
        }
    }
}
