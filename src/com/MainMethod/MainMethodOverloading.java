
package com.MainMethod;

public class MainMethodOverloading {

    /*
     * 1. Traditional entry point.
     * 2. Before JDK 25, this was the standard entry point
     *    for launching a Java application.
     * 3. If the traditional main method is modified incorrectly,
     *    compilation may succeed, but the JVM may fail to launch
     *    the application because it cannot find a valid entry point.
     */

    public static void main(String[] args) {

        System.out.println("Traditional main method...");

        // Calling overloaded main methods
        main();
        main(new int[]{10, 20, 30});

        // Checking command-line arguments
        if (args.length == 0) {

            System.out.println("Traditional main with zero arguments...");

        } else {

            System.out.println("Traditional main with arguments...");

            for (String s : args) {
                System.out.println(s);
            }
        }

        /*
         * Recursive method calling.
         * Each call creates another stack frame.
         * Eventually, it can cause StackOverflowError.
         */
        main(new String[]{"vardhan", "mydhili", "luchi"});
    }

    /*
     * This is an overloaded main method.
     * It is a normal static method, not the traditional entry point.
     * Return type can be different in an overloaded method.
     */

    static int main() {

        System.out.println("Main method with no arguments...");

        return 1;
    }

    /*
     * Another overloaded main method.
     * Different parameter type: int[]
     */

    public static void main(int[] a) {

        System.out.println("Main method with different arguments...");

    }
    
    
    /*
     *Main method rules in JDK 25:
     *
     * 1. The Java launcher searches for an eligible main method.
     *
     * 2. An eligible main method must:
     *    - Have the name main.
     *    - Be public or package-accessible (not private).
     *    - Be static or an instance method.
     *    - Return void.
     *    - Have either no parameters or one String[] parameter.
     *
     * 3. If the selected main method is static, it is invoked directly.
     *
     * 4. If the selected main method is an instance method,
     *    the launcher creates an instance of the class and invokes it.
     *
     * 5. If multiple eligible main methods exist, the traditional
     *    static main(String[] args) is preferred over the other forms.
     *      1. public static void main(String[] args){}
	      	2. void main(String[] args){}// static or instance
	     	3. void main(){}// static instance
     */
    
    ///valid but for execution not accessed
			//    private void main() {
			//    	System.out.println("hello");
			//    }

}
