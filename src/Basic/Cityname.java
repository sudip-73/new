import java.util.Scanner;

public class Cityname
{
    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter word the a to f ");
        char word = scanner.next().charAt(0);

        if(word=='a'){System.out.println("ahemdabad");}
            else if (word == 'b') {System.out.println("bhemdabad");}
            else if (word == 'c') {System.out.println("cahemdabad");}
            else if (word == 'd') {System.out.println("dhemdabad");}
            else if (word == 'e') {System.out.println("ehemdabad");}
            else if (word == 'f') {System.out.println("fhemdabad");}
            else {System.out.println("invalid word");}


    }
}
