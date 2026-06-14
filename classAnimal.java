
class Animal
{
    //ATTRIBUTE:
    String animal_name;
    String animal_specie;
    int animal_age;
    String animal_color;
    float animal_weight;

    //METHODS
    void eat()
    {
        System.out.println("Animal name is " + animal_name);
    }
    void sleep()
    {

    }
    void run()
    {
        System.out.println("and it has feet, can run.");
    }
    void make_sound()
    {

    }
}


public class classAnimal {
    public static void main(String[] args) {
     
        Animal animal_1 = new Animal();
        Animal animal_2 = new Animal();

        animal_1.animal_name = "dog";
        animal_1.animal_color = "white";
        animal_1.eat();
        animal_1.run();

        animal_2.animal_name = "Horse";
        animal_2.animal_color = "Brown";
        animal_2.eat();
        animal_2.run();
    }
}
