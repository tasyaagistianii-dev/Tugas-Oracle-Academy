package polymorphismApp;

class A {
    void callthis() {
        System.out.println("Inside Class A's Method!");
    }
}

class B extends A {
    void callthis() {
        System.out.println("Inside Class B's Method!");
    }
}

class C extends A {
    void callthis() {
        System.out.println("Inside Class C's Method!");
    }
}

public class DynamicDispatch {
    public static void main(String args[]) {
        A a = new A();
        B b = new B();
        C c = new C();

        A ref; // Variabel referensi bertipe superclass (A)

        ref = b; 
        ref.callthis(); // Memanggil method class B

        ref = c; 
        ref.callthis(); // Memanggil method class C

        ref = a; 
        ref.callthis(); // Memanggil method class A
    }
}