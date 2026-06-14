
//to check wheterh a num is neg or pos
import java.util.Scanner;

public class posNeg
{
    public static void main(String[] ar)
    {
        int a;
        System.out.print("Enter a number.");
        Scanner input = new Scanner(System.in);
        a = input.nextInt();

        if(a >= 0)
            System.out.println("NUmber is positive.");
        else
            System.out.println("Number is negative.");
    }
}