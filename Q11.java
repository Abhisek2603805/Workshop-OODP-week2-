
package week2;

public class Q11 {

    interface Readable {
        void read();
    }

    interface Writable {
        void write();
    }

    static class Book implements Readable, Writable {

        @Override
        public void read() {
            System.out.println("Reading a book.");
        }

        @Override
        public void write() {
            System.out.println("Writing a book.");
        }
    }

    public static void main(String[] args) {

        Book b = new Book();

        b.read();
        b.write();
    }
}
