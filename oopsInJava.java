
class Student 
{
    String studentName;
    int studentAge;

    void PrintInfo()
    {
        System.out.println(studentName);
        System.out.println(studentAge);
    }

    Student()   //non parameterized const
    {
        System.out.println("This is info of a student.");
    }

    Student(String name, int age) //parameterized const
    {
        System.out.println(name + age);
    }

}



class Pen 
{

    String color;
    String type;

    public void printProp()
    {
        System.out.println(this.color);
        System.out.println(this.type);
    }
}


public class oopsInJava {
    public static void main(String[] args) 
    {
        Student st1 = new Student("SADAF", 24);
        
        st1.studentName = "USMAN";
        st1.studentAge = 25;
        
        // st1.PrintInfo();
        Student st2 = new Student();

        Pen pen1 = new Pen();
        pen1.color = "red";
        pen1.type = "Piano";
    }
}
