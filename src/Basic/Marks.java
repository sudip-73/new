import java.util.Scanner;

public class Marks {



    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the maths mark");
        int math = scanner.nextInt();
        System.out.println("Enter the eng mark");
        int eng = scanner.nextInt();
        System.out.println("Enter the sci mark");
        int sci = scanner.nextInt();

        int Total = math + eng + sci;
        System.out.println("The total marks are: " + Total);
        double percent = Total/3;
        System.out.println("The percent marks are: " + percent);

        if(percent < 40) {
            System.out.println("Fail");
        }
        else if(percent >= 40 && percent < 50) {
            System.out.println("Grad C");
        }
        else if(percent >= 50 && percent < 60) {
            System.out.println("Grad B");
        }
        else if(percent >= 60 && percent < 70) {
            System.out.println("Grad A");
        }
        else if(percent >= 70 && percent < 100) {
            System.out.println("Grad A+");
        }
        else {
            System.out.println("Invalid");
        }
    }

}
