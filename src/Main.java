
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // 1. Add Book
    public static void addBook() {

        System.out.print("Enter Book ID: ");
        int id = Integer.parseInt(sc.nextLine());

        // Check duplicate ID
        for (Book b : books) {
            if (b.getId() == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Book b = new Book(id, title, author);
        books.add(b);

        System.out.println("Book Added Successfully!");
    }

    // 2. View All Books
    public static void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        System.out.println("\n----- BOOK DETAILS -----");

        for (Book b : books) {
            b.displayBook();
        }
    }

    // 3. Search Book
    public static void searchBook() {

        System.out.print("Enter Book ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Book b : books) {
            if (b.getId() == id) {
                System.out.println("\nBook Found!");
                b.displayBook();
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 4. Issue Book
    public static void issueBook() {

        System.out.print("Enter Book ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Book b : books) {

            if (b.getId() == id) {

                if (b.isAvailable()) {
                    b.issueBook();
                    System.out.println("Book Issued Successfully!");
                } else {
                    System.out.println("Book Is Already Issued!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 5. Return Book
    public static void returnBook() {

        System.out.print("Enter Book ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Book b : books) {

            if (b.getId() == id) {

                if (!b.isAvailable()) {
                    b.returnBook();
                    System.out.println("Book Returned Successfully!");
                } else {
                    System.out.println("Book Was Not Issued!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 6. Delete Book
    public static void deleteBook() {

        System.out.print("Enter Book ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Book b : books) {

            if (b.getId() == id) {
                books.remove(b);
                System.out.println("Book Deleted Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 7. Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("    LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.println("================================");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please Enter a Valid Number!");
                continue;
            }

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    deleteBook();
                    break;

                case 7:
                    System.out.println("Thank You for Using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
