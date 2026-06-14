
class Shape {

    int peri;
}

class Triangle extends Shape {

    public void pr()
    {
        System.out.println("fun");
    }
    
}

public class inheritance {

    public static void main(String[] args) {
        Triangle sh1 = new Triangle();
        sh1.peri = 34;
        
    }
}