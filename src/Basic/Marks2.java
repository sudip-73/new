import java.util.Scanner;

public class Marks2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the maths mark");
        int math = scanner.nextInt();
        System.out.println("Enter the eng mark");
        int eng = scanner.nextInt();
        System.out.println("Enter the sci mark");
        int sci = scanner.nextInt();


        if ((math >=35)&&(eng >=35)&&(sci >=35)){
            System.out.println("Pass");
        }

        else {
            System.out.println("Fail");
        }
    }
    }

