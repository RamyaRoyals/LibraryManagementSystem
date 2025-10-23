import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private List<Book> issuedBooks;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void issueBook(Book book) {
        if (book.isIssued()) {
            System.out.println("Book '" + book.getTitle() + "' is already issued to someone else.");
        } else {
            book.issueBook();
            issuedBooks.add(book);
        }
    }

    public void returnBook(Book book) {
        if (issuedBooks.contains(book)) {
            book.returnBook();
            issuedBooks.remove(book);
        } else {
            System.out.println("You didn't issue this book.");
        }
    }

    public void displayUserDetails() {
        System.out.println("\nUser ID: " + userId + ", Name: " + name);
        System.out.println("Issued Books:");
        if (issuedBooks.isEmpty()) {
            System.out.println("  No books issued.");
        } else {
            for (Book b : issuedBooks) {
                System.out.println("  - " + b.getTitle());
            }
        }
    }
}
