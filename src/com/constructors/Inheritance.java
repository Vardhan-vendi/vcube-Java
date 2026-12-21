
package com.constructors;

class Demo {

    Demo() {
        System.out.println("parent");
    }
}

public class Inheritance extends Demo {

    int x = 10;

    Inheritance() {
        System.out.println("child");
        //System.out.println(x); illegal

        // Java 25 allows this statement before this()
        this(10);
    }

    Inheritance(int x) {
    	
        System.out.println("Parameterized child");
        System.out.println("Parameter: " + x);
    }

    public static void main(String[] args) {

        Demo d = new Inheritance();

    }
}
