import java.util.Scanner;

public class Sales {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the sale amount ");
        double amount  = scanner.nextDouble();

        if (amount>=50000){
            System.out.println("Commision is "+ amount*0.35);
        }
        else if (amount>=30000 ) {
            System.out.println("Commision is "+ amount*0.20);
        }
        else if (amount>=20000 ) {
            System.out.println("Commision is "+ amount*0.10);
        }
        else if (amount>=10000 ) {
            System.out.println("Commision is "+ amount*0.05);
        }
        else {
            System.out.println("Commision is "+ amount*0.02);
        }
    }
}
