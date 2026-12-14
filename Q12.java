
package week2;

public class Q12 {

    interface A {
        default void show() {
            System.out.println("Interface A show method.");
        }
    }

    interface B {
        default void show() {
            System.out.println("Interface B show method.");
        }
    }

    static class C implements A, B {

        @Override
        public void show() {
            A.super.show();
            B.super.show();
            System.out.println("Class C show method.");
        }
    }

    public static void main(String[] args) {

        C obj = new C();

        obj.show();
    }
}
