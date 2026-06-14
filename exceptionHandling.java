//EXCEPTION HANDLING means exceptions are like errors but not errors
// due to some exception the remaining line of code do not run
// so we catch the exception and run the remaining code
// we can't handle errors until we fix them and can handle exceptions so called exception handling
// we do that through key words called try and catch.

public class exceptionHandling {
    
    public static void main(String[] a)
    {
        //where there is possiblity of exception, we write that piece of code
        //inside try block
        //and how to handle that exception, we write inside catch block


        // int[] marks = {90, 89, 96};
        // System.out.println(marks[5]); //exception
        // System.out.println("Student name is USMAN."); //won't print also


        //re writting above code
        int[] marks = {90, 89, 96};
        try{    //lines that may cause exceptions are written in try block
            System.out.println(marks[5]); //exception
        } 
        catch(Exception excep){
            //lines for what to do after catching the exception
        }
        System.out.println("Student name is USMAN."); //will print now
    }
}
