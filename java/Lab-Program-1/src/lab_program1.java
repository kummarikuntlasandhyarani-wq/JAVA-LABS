public class lab_program1 {
    public static void main(String[] args) {
                Book b1 = new Book();
                Book b2 = new Book("Java Programming", "James Gosling", 650.0);
                Book b3 = new Book("Python Programming", "Guido van Rossum");

                System.out.println("BOOK DETAILS");
                System.out.println("======================");

                b1.display();
                b2.display();
                b3.display();
            }
        }
class Book {
    String title;
    String author;
    double price;

    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    void display() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}