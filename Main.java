import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        
        library.addBook(new Book("B1", "Java Programming", "James Gosling"));
        library.addBook(new Book("B2", "Data Structures", "Robert Lafore"));
        library.addUser(new User("U1", "Ram"));
        library.addUser(new User("U2", "Sita"));

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Show all books");
            System.out.println("2. Show all users");
            System.out.println("3. Issue a book");
            System.out.println("4. Return a book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> library.showAllBooks();
                case 2 -> library.showAllUsers();
                case 3 -> {
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter User ID: ");
                    String userId = sc.nextLine();
                    library.issueBook(bookId, userId);
                }
                case 4 -> {
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter User ID: ");
                    String userId = sc.nextLine();
                    library.returnBook(bookId, userId);
                }
                case 5 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
