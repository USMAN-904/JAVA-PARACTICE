import java.util.Scanner;

public class vowelCons
{
    public static void main(String[] ar)
    {
        String ch = new String();
        System.out.print("Enter any letter:");
        Scanner input = new Scanner(System.in);

        ch = input.next();
        switch (ch) {
            case "a":
            case "e":
            case "i":
            case "o":
            case "u":
            case "A":
            case "E":
            case "I":
            case "O":
            case "U":
                System.out.println("vowel.");
                break;
        
            default:
                System.out.println("Consonant.");
                break;
        }

    }
}