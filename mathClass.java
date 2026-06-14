
public class mathClass{
    public static void main(String[] args){
        //Math class funtions
        System.out.println(Math.max(5,6));
        System.out.println(Math.min(5,6));
        System.out.println(Math.random());  //always produce float value between 0 and 1
        System.out.println((int)(Math.random()*100));//if we convert to int, it's 0 
                                                //(less than 1 float value = 0 int value)
                                                 //so we multiply by 100, to generate greater
                                                 //than 0 integer value.
    }
}