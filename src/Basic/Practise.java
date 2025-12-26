import java.util.Scanner;

public class Practise {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your number ");
        int number = scanner.nextInt();
         String result =(number % 2 == 0) ? ("number is even") : ("number is odd");
        System.out.println(result);

    }

}
