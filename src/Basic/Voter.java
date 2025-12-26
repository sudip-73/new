import java.util.Scanner;

public class Voter {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the Age");
        int age=scanner.nextInt();
        if (age>=18)
        {System.out.println("You can eligibale for vote");}
        else
            {System.out.println("You can NOT eligibale for vote");}

    }
}
