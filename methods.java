// normally a block of code that does somthing and can be called again and again are called funtion
// funtions reduce redundency and increase reusability
// where if the same block of code is inside a class then it is refered as method.

public class methods {
    
    

    public static void main(String[] args)
    {
        System.out.println("this is main method.");
        printName("USMAN");
        Sum(5, 6);
    }


    //methods other than main()
    
    public static void printName(String name)
    {
        System.out.println(name);
    }

    public static void Sum(int a, int b)
    {
        int sum = a + b;
        System.out.println(sum);
    }
}
