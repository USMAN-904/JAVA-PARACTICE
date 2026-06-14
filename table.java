import java.util.Scanner;

public class table {

    public static void main(String[] args) {
        int num;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter nu:");
        num = sc.nextInt();
        for(int i=1; i<=12; i++)
        {
            System.out.println(num + " X " + i + " = " + num*i);
        }
    }
  

}
