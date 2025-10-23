import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book '" + book.getTitle() + "' added to the library.");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User '" + user.getName() + "' added to the library system.");
    }

    public Book findBookById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) {
                return b;
            }
        }
        return null;
    }

    public User findUserById(String userId) {
        for (User u : users) {
            if (u.getUserId().equals(userId)) {
                return u;
            }
        }
        return null;
    }

    public void issueBook(String bookId, String userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book != null && user != null) {
            user.issueBook(book);
        } else {
            System.out.println("Invalid Book ID or User ID.");
        }
    }

    public void returnBook(String bookId, String userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book != null && user != null) {
            user.returnBook(book);
        } else {
            System.out.println("Invalid Book ID or User ID.");
        }
    }

    public void showAllBooks() {
        System.out.println("\n--- Library Books ---");
        for (Book b : books) {
            b.displayBookDetails();
        }
    }

    public void showAllUsers() {
        System.out.println("\n--- Registered Users ---");
        for (User u : users) {
            u.displayUserDetails();
        }
    }
}
