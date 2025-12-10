/*
 * Program demonstrating Final, Static, and Dynamic Binding
 */
class Parent {
    // Final variable
    final int value = 10;
    
    // Final method: Cannot be overridden (Static Binding)
    final void finalMethod() {
        System.out.println("Final method of parent.");
    }
    
    // Static method: Static Binding
    static void staticMethod() {
        System.out.println("Static method of parent.");
    }
    
    // Non-static method: Dynamic Binding (can be overridden)
    void show() {
        System.out.println("Show in parent class.");
    }
}

class Child extends Parent {
    // Cannot override finalMethod() - ERROR

    // Static method hiding, not overriding (Static Binding)
    static void staticMethod() {
        System.out.println("Static method of child.");
    }

    // Method Overriding: Dynamic Binding
    @Override
    void show() {
        System.out.println("Show in child class.");
    }
}

public class BlockInitializerDemo {
    public static void main(String args[]) {
        Parent obj = new Child(); // Parent Reference, Child Object

        // 1. Final Method (Static Binding) -> always calls parent's method
        obj.finalMethod(); 

        // 2. Static Method (Static Binding) -> calls method based on Reference Type (Parent)
        obj.staticMethod(); // or Parent.staticMethod()

        // 3. Overridden Method (Dynamic Binding) -> calls method based on Object Type (Child)
        obj.show(); 
    }
}