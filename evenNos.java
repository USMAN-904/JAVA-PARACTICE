//TWO WAYS TO PRINT EVEN OR ODD NOS
import java.util.Scanner;

public class evenNos {
    public static void main(String[] args) {
        
        // for (int i = 0; i<= 50; i++)
        // {
        //     if(i % 2 == 0)
        //         System.out.println(i);
        // }

        //METHOD 2ND
         for (int i = 0; i<= 50; i+=2)  // inc by two
            System.out.println(i);
    }
}
