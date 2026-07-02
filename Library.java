import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\nLibrary Books");
        System.out.println("-------------------------------------");

        for (Book book : books) {
            book.displayBook();
        }
    }

    public void issueBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (!book.isIssued()) {
                    book.issueBook();
                    System.out.println("Book Issued Successfully.");
                } else {
                    System.out.println("Book already issued.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void returnBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println("Book Returned Successfully.");
                } else {
                    System.out.println("Book is already available.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

}