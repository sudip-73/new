import java.util.Scanner;

public class Day {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Number of Days");
       int day = input.nextInt();

       if (day==7)
       {
           System.out.println("Enter the Day Sunday");
       }
       else if (day==1)
       {
           System.out.println("Enter the Day Monday");
       }
       else if (day==2) {
           System.out.println("Enter the Day Tuesday");
       }
       else if (day==3) {
           System.out.println("Enter the Day Wednesday");
       }
       else if (day==4) {
           System.out.println("Enter the Day Thursday");
       }
       else if (day==5) {
           System.out.println("Enter the Day Friday");
       }
       else if (day==6) {
           System.out.println("Enter the Day Saturday");
       }
       else {
           System.out.println("Invalid Day");
       }


    }
}
