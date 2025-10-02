import java.util.Scanner;

public class userinput{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter your name ");
        String name=sc.nextLine();

        System.out.println("Enter your Age:");
        int age =sc.nextInt();

        if (age>= 18) {
                 System.out.println("ur eligible for voting");            
        }
        else{
            System.out.println("sry ur not eligible for voting!!");
        }


    }
}