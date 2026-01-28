class Book {
    int bookId;
    String title;
    double price;

    Book(int bookId, String title, double price) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
    }

    void display() {
        System.out.println("Book ID: " + bookId + ", Title: " + title + ", Price: " + price);
    }
}

public class Shuyaib {
    public static void main(String[] args) {
        Book[] books = new Book[5];

        books[0] = new Book(101, "Java Programming", 550);
        books[1] = new Book(102, "Data Structures", 480);
        books[2] = new Book(103, "Algorithms", 600);
        books[3] = new Book(104, "OOP Concepts", 450);
        books[4] = new Book(105, "Database Systems", 700);

        System.out.println("Books with price > 500:");
        for (Book b : books) {
            if (b.price > 500) {
                b.display();
            }
        }

        double sum = 0;
        for (Book b : books) {
            sum += b.price;
        }
        double avg = sum / books.length;
        System.out.println("Average Price of all books: " + avg);
    }
}