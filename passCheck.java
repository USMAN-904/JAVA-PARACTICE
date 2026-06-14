import java.util.Scanner;

public class passCheck {
    public static void main(String[] args) {
        
        String passw = "usman";
        String passw2;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password:");
        passw2 = sc.next();
        
        while (passw2.equals(passw)) {  //string fun - string.equals("string")
            System.out.println("Correct password.");
            System.out.print("Enter password:");
            passw2 = sc.next();
            
        }
    }
}
