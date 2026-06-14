import java.util.Scanner;



public class TernaryOp {
    public static void main(String[] args) {
        int num;
        Scanner input = new Scanner(System.in);
        System.out.print("Input your num:");
        num = input.nextInt();

        String chDigit = (num % 2 == 0) ? "Even" : "Odd";   ///ter op
        System.out.println(chDigit);
        //OR in one line
        // System.out.println((num % 2 == 0) ? "Even" : "Odd");
    }
}
