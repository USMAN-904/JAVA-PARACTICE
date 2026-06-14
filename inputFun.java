import java.util.Scanner;

public class inputFun
{
    public static void main(String[] args)
    {
        //to take input in java file we need Scanner named class
        Scanner sc = new Scanner(System.in);

        System.out.println("input your first name:");
        String fname = sc.next();
       
        System.out.println("Input your ful name:");
        String fulName = sc.nextLine();

            

        System.out.println("input your age:");
        byte age = sc.nextByte();

        System.out.println("Enter your marks");
        short marks = sc.nextShort();

        System.out.println("Enter your distace in meters:");
        int distace = sc.nextInt();

        System.out.println("Enter your mobile No:");
        long number = sc.nextLong();


        System.out.println("Input your height:");
        float height = sc.nextFloat();

        System.out.println("Enter comp value of pi:");
        double pi = sc.nextDouble();


        System.out.println("input your status true/false:");
        boolean status = sc.nextBoolean();

        System.out.println("input your initial:");
        char initial = sc.next().charAt(0);
    }
}