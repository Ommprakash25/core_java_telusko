package oop;

class AdvancedCalculator extends Calculator {

    @Override
    public int add(int num1, int num2){
        System.out.println("Own");
        return num1+num2;
    }
}

// Inheritance
public class Demo2 {
    // check Demo2.java
    public static void main(String[] args) {
        AdvancedCalculator adc = new AdvancedCalculator();
        System.out.println(adc.add(5, 5)); // own add
        
        //check Demo2.txt
    }
}
