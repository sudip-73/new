import java.util.Scanner;

public class Average {
    public void other(){
        Scanner scanner = new Scanner(System.in);

        int sum =0;
        for(int i=1;i<=5;i++){
            System.out.println("Enter the "+i+" number");
            sum+=scanner.nextInt();
        }
        System.out.println("The average is "+sum/5);

    }



    public static void main(String[] args) {
        Average a = new Average();
        a.other();


//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the first number");
//        int a = scanner.nextInt();
//        System.out.println("Enter the second number");
//        int b = scanner.nextInt();
//        System.out.println("Enter the third number");
//        int c = scanner.nextInt();
//        System.out.println("Enter the fourth number");
//        int d = scanner.nextInt();
//        System.out.println("Enter the fifth number");
//        int e = scanner.nextInt();
//
//        int total = a +b +c +d +e;
//        System.out.println("Total is "+total);
//
//        double avg = total/5;
//        System.out.println("Average is "+avg);

    }
}
