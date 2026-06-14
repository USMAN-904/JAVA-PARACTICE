// STring is not primitive data type - check notebool for reference
// strings are immutable in java means actual string don't change, java creates another str with changes
class Stringg{
    public static void main(String[] args){
        String name = "USMAN";
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.charAt(3));
        System.out.println(name.substring(0,3));
        //System.out.println(name.replace(oldChar:'S', newChar: 'C'));
        System.out.println(name.equals("USMAN")); //can be used in while loop condition

    }
}