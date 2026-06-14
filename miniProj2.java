import java.util.Scanner;
import java.util.Random;

public class miniProj2 
{
    public static void main(String[] args) 
    {
        
        int RandomNum, userGuess = 0;
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        RandomNum = rand.nextInt(100) + 1;

        while (userGuess != RandomNum) 
        {
            System.out.print("Enter your Guess:");
            userGuess = sc.nextInt();

            if(userGuess > RandomNum)
                System.out.println("Your guess is greater.");
            else if(userGuess < RandomNum)
                System.out.println("Your guess is smaller.");
        }
        
        System.out.println("Now you guessed the correct num.");
        System.out.println("The random num was:" + RandomNum);

    }
}
