import java.util.Scanner;

public class vovelconstatn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the any Alphabeat");
        char alphabeat = input.next().charAt(0);
        alphabeat = Character.toLowerCase(alphabeat);

        if (alphabeat=='a'||alphabeat=='e'||alphabeat=='i'||alphabeat=='o'||alphabeat=='u'){
            System.out.println("Input latter is Vovels");
        }
        else {
            System.out.println("Input latter is Consonants ");
        }
    }
}
