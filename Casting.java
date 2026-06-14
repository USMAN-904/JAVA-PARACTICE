
public class Casting{
    public static void main(String[] args){
        //CASTING is the process of changing data types during execution
        //TWO TYPES implicit and explicit type casting
        //IMPLICIT java compiler does itself, and EXPLICIT we do
        double price = 100.00;
        double finalprice = price + 18;

        System.out.println(finalprice);

        int price2 = 100;
        //int finalprice2 = price2 + 18.5; //error:lossy conversion from double to int
        int finalprice2 = price2 + (int)18.5; //we explicitly force
        System.out.println(finalprice2); 
    }
}