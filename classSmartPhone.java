// Git tracks the changes, and GitHub brings the community together.
class SmartPhone
{
    //ATTRIBUTE OR DATA OR VARIABLES
    String model = null;
    String brand;
    int storage;
    float screenSize;

    //method or functions
    void printModel()
    {
        System.out.println(this.model);
    }
}



public class classSmartPhone {
    public static void main(String[] args) {
        SmartPhone ph1 = new SmartPhone();
        ph1.printModel();
    }
}
