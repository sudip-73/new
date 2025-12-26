import java.util.Scanner;

public class upercase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the word in upper case");
        String word = input.nextLine();

        System.out.println("enter the word in lower case  => "+ word.toLowerCase());
    }
}
