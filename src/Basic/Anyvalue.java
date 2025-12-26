import java.util.Scanner;

public class Anyvalue {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter eny value");
        char eny = scanner.next().charAt(0);

        if (eny >=0 && eny<=9) {
            System.out.println("this is number");
        }
        else if ((eny>='A' && eny>='Z') || (eny>='a' && eny>='z')) {
            System.out.println("this is alphabeat");

        }
        else {
            System.out.println("this is symboll");
        }
    }
}
