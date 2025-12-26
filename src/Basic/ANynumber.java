import java.util.Scanner;

public class ANynumber {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number ");
        int number = scanner.nextInt();

        if (number >1)
        {
            System.out.println("number is positive");
        }
        else if (number == 0)
        {
            System.out.println("number is zero");
        }
        else
        {
            System.out.println("number is negative");
        }

    }
}
