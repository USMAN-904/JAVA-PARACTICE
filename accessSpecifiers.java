//ACCESS SPECIFIERS/MODIFIERS are keywords written before a class, class_method or
//class_var to control its visibility/ACCESSABILITY.
//four types of access specifiers in JAVA
//PUBLIC: an element with public specifier can be accessed throughout the class, from
//outside its own class, and from other package as well.
//PRIVATE: can be accessed/used in its own class only. cann't be accessed from outside
//PROTECTED: protected elements can be used in its own and derived classes 
//DEFAULT: when there is no access specifier/blank, its default specifier. it can b accessed
//within the whole package, but other package can't access(that's the differc with public sp)

// package JAVA PARACTICE;

public class accessSpecifiers {
    public static void main(String[] args) {
        Samsung s1 = new Samsung();
        s1.brand = "Sam";
        s1.modelNo = 4545;
    }
}

class SmartPhone {
    String brand;
    int modelNo;

    void call()
    {

    }
    void sendMsg()
    {

    }
    void charge()
    {

    }
    
}

class Samsung extends SmartPhone {
    String color;
    void ai_Enalbled()
    {

    }
    
}
