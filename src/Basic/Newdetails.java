
import java.util.Scanner;

public class Newdetails {


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Your age: ");
        int age = scanner.nextInt();

        if(age >= 18){
            System.out.println("Your are apply for dl");
        }
        else{
            System.out.println("Your are not apply for dl");
        }

    }
}
