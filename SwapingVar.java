//SWAPPING USING THIRD VARIABLE
public class SwapingVar {
    public static void main(String[] args)
    {
        int a, b;
        a = 4;
        b= 3;
        int temp;

        temp = a;
        a = b;
        b = temp;

        System.out.println(a);
        System.out.println(b);
        Swap();
    }

    // SWAPPING WITHOUT USING THIRD VAR.
    public static void Swap()
    {
        int x=4, y=5;
        System.out.println("\nBefore Swapping\nx=" + x + "\ny=" + y);
        
        x = x + y; // x=4+5->9
        y = x - y;  //y=9-5->4
        x = x - y;  //x=9-4->5
        System.out.println("After Swapping\nx=" + x + "\ny=" + y);
        
    }
}


//IDEs for java: intelliJ, netbeans, eclips