package oop;

class A {

    public void show() {
        System.out.println("In show of A");
    }
}

class B extends A {

    public void show() {
        System.out.println("In show of B");
    }

    public void show2(){
        System.out.println("In show2 of B");
    }
}

public class Demo3 {
    public static void main(String[] args) {

        A obj = new B();
        obj.show(); // this will print B as it's an object of b
        // obj.show2(); wont work, as A class has no defination of show2 
        // In Java
        // The reference type decides what methods you can call
        // The object type decides which implementation runs (runtime polymorphism)
    }
}
