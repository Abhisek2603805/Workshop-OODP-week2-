
package week2;

public class Q10 {

    interface Swimable {
        void swim();
    }

    interface Flyable {
        void fly();
    }

    static class Duck implements Swimable, Flyable {

        @Override
        public void swim() {
            System.out.println("Duck can swim.");
        }

        @Override
        public void fly() {
            System.out.println("Duck can fly.");
        }
    }

    public static void main(String[] args) {

        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}
