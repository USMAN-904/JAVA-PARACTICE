import java.util.Scanner;
// Generating a random number and let the user guess it.

public class miniProj {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int RandomNum = (int)(Math.random()*100);
        int userNum;
        
        System.out.println("A RANDOM NUMBER IS GENERATED.");
        System.out.println("Guess the number:");
        int attempt = 1;

        do{
            userNum = sc.nextInt();
            if(userNum == RandomNum)
                {
                System.out.println("YOU GUESSED THE CORRECT NUMBER on " + attempt + "th attempt.");
                break;
                }
            else if(userNum > RandomNum)
                {
                System.out.println("YOUR NUMBER IS GREATER, Try again.");
                attempt++;
                }
            else
                {
                System.out.println("YOUR NUMBER IS SMALLER, Try again.");
                attempt++;
                }
        } while(userNum > 0);
        
        System.out.print("Random NUMBER WAS:" + RandomNum);
    }
}
