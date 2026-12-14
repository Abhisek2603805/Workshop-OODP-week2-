
package week2;

public class Q9 {

    interface Runnable {
        void run();
    }

    static class Car implements Runnable {

        @Override
        public void run() {
            System.out.println("Car is running.");
        }
    }

    public static void main(String[] args) {

        Car c = new Car();

        c.run();
    }
}
