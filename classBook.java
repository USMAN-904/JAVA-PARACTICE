
class Book{
    
    //data
    String name;
    String author;
    int pages;
    float price;

    // methods
    void book_name()
    {
        System.out.println("Book is " + name);
    }
    void book_author()
    {
        System.out.println("it is written by " + author);
    }
    void price()
    {
        System.out.println("it is Rs " + price);
    }
}

public class classBook {
    public static void main(String[] args) {

        Book math = new Book();
        math.name = "Algebra";
        math.author = "Junaid jamshed";
        math.price = 145.0f;
        math.book_name();
        math.book_author();
        math.price();

        Book eng = new Book();
        eng.name = "Eng class 7th";
        eng.author = "Kamreem alam";
        eng.book_name();
        eng.book_author();
        show();

    }

    static void show()
    {
        System.out.println("this is another method in mainClass.");
    }
    

}
