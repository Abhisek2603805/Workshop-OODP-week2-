
package week2;

public class Q4 {

    interface Flyable {
        void fly();
    }

    static class Bird implements Flyable {
        public void fly() {
            System.out.println("Bird can fly.");
        }
    }

    static class Animal {
        void eat() {
            System.out.println("Animal is eating.");
        }
    }

    static class Eagle extends Animal implements Flyable {
        public void fly() {
            System.out.println("Eagle can fly.");
        }
    }

    public static void main(String[] args) {

        Eagle e = new Eagle();

        e.eat();
        e.fly();
    }
}
