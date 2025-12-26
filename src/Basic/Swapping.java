import java.util.Scanner;

public class Swapping {
    public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter your first number ");
            int a1= scanner.nextInt();
            System.out.println("Enter your second number ");
            int a2= scanner.nextInt();

            int temp =a1;
            a1 = a2;
            a2 = temp;
            System.out.println("first number "+a1);
            System.out.println("second number "+a2);



    }
}
