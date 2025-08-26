class Book {
    String title;
    String Author;
    int price;


    Book(String title, String Author, int price) {
        this.title = title;
        this.Author = Author;
        this.price = price;
    }

    void displaydetails() {
        System.out.println("Title : " + title);
        System.out.println("Author : " + Author);
        System.out.println("Price : " + price);
    }
}

public class BookDetails {
    public static void main(String[] args) {
        Book b1 = new Book("Jungle","Jack",500);
        b1.displaydetails();
    }
}
