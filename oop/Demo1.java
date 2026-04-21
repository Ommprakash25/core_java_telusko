package oop;

class Mobile {

    private String name; // instance var, defined in class
    private String price;
    private String brand;
    static String type;

    static {
        type = "Not set";
    }
    // The above snippet is a static block, It will be executed only once, regardless of how many times an object is created of that class
    // reason ??
    // As it is a static block it will be running when class loads, and class loads only once

    public void showDetails(){
        String nameCopy = this.name; // nameCopy is local variable, defined in method
        System.out.println("Name : "+nameCopy+", Price : "+price+", Brand : "+brand+", Type : "+type);
    }

    public static void showType(){
        System.out.println("Type : "+type);
        // Cannot access other variables as they are non-static directly
        // Static fields can be accessed by static methods, because when class loads
        // it should be there, other non-static fields depend upon object creation
        // Objects should contain static properties whenever they are initialized so,
        // static fields can be called in static methods only
    }

    public static void showType2(Mobile mobile){
        System.out.println("Name : "+mobile.name+", Price : "+mobile.price+", Brand : "+mobile.brand+", Type : "+type);
        // Now we are able to call non-static fields in static methods because the object the refernce is passed
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }
    
}

class Laptop {

    static{
        System.out.println("Laptop class loaded.");
    }
}

public class Demo1 {

    public static void main(String[] args) throws Exception{
        Mobile m1 = new Mobile();
        m1.type = "Expensive";
        m1.setName("Samsung");
        m1.showDetails();

        Mobile m2 = new Mobile();
        m2.setName("Apple");
        m2.showDetails();

        // Notice that I have set value for m1.type but it is being set in m2 as well
        // Why ??
        // Because the variable type is shared across the class now, same for every instace
        // of that class, regardless of what you have defined earlier

        Mobile m3 = new Mobile();
        m3.setName("OnePlus");
        m3.type = "Mid";

        m1.showDetails();
        m2.showDetails();
        m3.showDetails();

        // Now type of Mobile is Mid for every mobile instance, it was declared via m1,
        // but changed everywhere via m3, because type is static
        // but as it is common for all of the instance of that class, we can directly call it via
        // Classname.variable 

        Mobile.type = "Not good enough";
        m1.showDetails();
        m2.showDetails();
        m3.showDetails();


        // So static fields (var/method) are class memebers not object memebers
        // In Mobile class type is class memeber, rest are object/instance members

        Mobile.showType();
        // check Demo1.txt
        Mobile.showType2(m3);


        Class.forName("oop.Laptop");
        // check Demo1.txt

        new Mobile(); // Anonymous objects
        Mobile m4 = new Mobile(); // Referenced object
    }
}