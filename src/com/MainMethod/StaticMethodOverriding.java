
package com.MainMethod;

class Parent {

    void welcome() {
        System.out.println("Parent welcome()");
    }

    static void display() {
        System.out.println("Hello, it's parent...");
    }
}

class Child extends Parent {

    // Instance method overriding
    @Override
    void welcome() {
        System.out.println("Child welcome()");
    }

    // Static method hiding (NOT overriding)
    static void display() {
        System.out.println("Hello, it's child...");
    }
}

public class StaticMethodOverriding {

    public static void main(String[] args) {

        System.out.println("Main method started...");

        Parent c = new Child(); // Upcasting

        /*
         * Instance method:
         * Method execution depends on the actual object.
         * Runtime polymorphism takes place.
         */
        c.welcome(); // Child welcome()

        /*
         * Static method:
         * Method selection depends on the reference type.
         * This is called static method hiding.
         */
        c.display(); // Hello, it's parent...

        // Calling static methods using class names
        Parent.display(); // Hello, it's parent...
        Child.display();  // Hello, it's child...
        
        ///You cannot override a static method with an instance method
        /// You cannot hide an instance method using a static method.
        /// @Override cannot be used for static method hiding.
        /// Compilation error because a static method cannot override an instance method or another static method.
        /// 
    }
}
