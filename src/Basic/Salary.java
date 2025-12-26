import java.util.Scanner;

public class Salary {
     public static void main(String[] args) {
         Scanner scanner=new Scanner(System.in);
         System.out.println("Basic salary");
         double salary=scanner.nextDouble();

         double HRA = salary * 0.10;
         double DA =  salary * 0.08;
         double TA =  salary * 0.09;
         double PF =  salary * 0.20;

         double Gorsssalary = salary+ HRA + DA + TA - PF;

         System.out.println("Gross salary is: "+Gorsssalary);

     }

}
