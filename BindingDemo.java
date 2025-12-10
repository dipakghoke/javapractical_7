/*
 * Program demonstrating Static & Instance Block Initializers
 */
class BlockDemo {
    static int staticValue;
    int instanceValue;

    // Static block -> runs only once when class is loaded
    static {
        staticValue = 100;
        System.out.println("Static Block Executed: Static Value = " + staticValue);
    }

    // Instance block -> runs every time an object is created
    {
        instanceValue = 50;
        System.out.println("Instance Block Executed: Instance Value = " + instanceValue);
    }

    // Constructor -> runs after instance blocks
    BlockDemo() {
        // Constructor is Executed after instance block
        instanceValue = 80; // Value overridden by constructor
        System.out.println("Constructor Executed: Instance Value = " + instanceValue);
    }
}

public class BindingDemo {
    public static void main(String args[]) {
        System.out.println("--- Creating Object 1 ---");
        BlockDemo obj1 = new BlockDemo();

        System.out.println("--- Creating Object 2 ---");
        BlockDemo obj2 = new BlockDemo(); 
        
        // Note: Static block will not execute again for obj2
    }
}