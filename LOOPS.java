public class LOOPS {
    
    public static void main(String[] args)
    {
        //for loop
        //the var declared in for loop is only used only inside this loop. for outside use u hav to re declare
        
        for(int i=1; i<11; i++)     // to reverse (int i=10; i>0; i--). 
            System.out.println(i);  

        
        //while loop
        int i=9;        //that i was for 'for loop', we declared again for while loop. legal.
        while(i>0)
        {
            System.out.println(i);
            i--;
        }

        //do while loop
        int j=2;
        do
        {
            System.out.println(j);
            j++;
        } 
        while(j<=10);

    }
}
