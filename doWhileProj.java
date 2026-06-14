import java.util.Scanner;

public class doWhileProj 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int num;
        do{
            System.out.println("Enter any Num (0 to END):");
            num = sc.nextInt();

        } while(num != 0);
        System.out.println("THE END");
    }
}
