
package week2;

public class Q8 {

    abstract static class Appliance {

        void turnOn() {
            System.out.println("Appliance is turned on.");
        }

        abstract void operate();
    }

    static class WashingMachine extends Appliance {

        @Override
        void operate() {
            System.out.println("Washing machine is washing clothes.");
        }
    }

    public static void main(String[] args) {

        WashingMachine w = new WashingMachine();

        w.turnOn();
        w.operate();
    }
}
