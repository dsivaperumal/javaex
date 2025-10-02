import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        int count=0;
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the no :");
        int a=sc.nextInt(); 

        for(int i=1;i<=a;i++){
            if(a%i==0)
            count++;
        }
        if(count==2){
                System.out.println("this is a prime no:"+a);
                    }
                    else{
                        System.out.println("this is not a prime try again");
                    }
    }
}
