import java.util.Arrays;

public class Array{
    public static void main(String [] args){
        //array: a collection of int values

        int[] marks = new int [3]; //new keyword is used to create not primitive data types 
                                     // (obj is also created with new b/c it's too non-primitive)
        marks[0] = 74;
        marks[1] = 54;
        marks[2] = 34;

        System.out.println(marks);   //can't print whole values, will print a garbage value
                                     // the output of above line was [I@659e0bfd
        System.out.println(marks[0]); 
        System.out.println(marks[1]); 
        System.out.println(marks[2]); 

        System.out.println(marks.length);   //length is a property of arrays not a fun so ()missing 
        Arrays.sort(marks); //sort method is defined in builin class Arrays, so imported above.
        System.out.println(marks[0]); //initially marks[0]=74

        //if we initilize the array at time of declaration, then there is no need of 'new' keyword
        int[] marks2 = {23,45,34}; //legal

        // two-D array
        int[][] finalMarks = {{34,45,56}, {32,33,45}};
        System.out.print(finalMarks[1][1]);
    }
}