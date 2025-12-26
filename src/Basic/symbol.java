import java.util.Scanner;

public class symbol {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number ");
        int a = scanner.nextInt();
        System.out.println("Enter the second number ");
        int b = scanner.nextInt();
        System.out.println("Enter the Symboll ");
        char sbl = scanner.next().charAt(0);


        if(sbl == '+'){
            System.out.println("your symboll is + so this is result is => "+(a+b));
        }
        else if (sbl== '-'){
            System.out.println("your symboll is + so this is result is => "+(a-b));
        }
        else if (sbl == '%'){
            System.out.println("your symboll is + so this is result is => "+(a%b));
        }
        else if (sbl == '/'){
            if (b!=0){
                System.out.println("your symboll is + so this is result is => "+(a/b));
            }
            else {
                System.out.println("not divided by zero");
            }
        }
        else {
            System.out.println("invalid symbol");
        }
    }
}
