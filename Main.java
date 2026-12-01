import model.*;
import service.LibraryService;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static LibraryService library = new LibraryService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Book Management");
            System.out.println("2. Student Management");
            System.out.println("3. Librarian Management");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Available Books");
            System.out.println("7. Issued Books");
            System.out.println("8. Overdue Books");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    bookMenu();
                    break;

                case 2:
                    studentMenu();
                    break;

                case 3:
                    librarianMenu();
                    break;

                case 4:
                    System.out.print("Student ID: ");
                    String studentId = sc.nextLine();

                    System.out.print("Book ID: ");
                    String bookId = sc.nextLine();

                    library.issueBook(studentId, bookId);
                    break;

                case 5:
                    System.out.print("Loan ID: ");
                    String loanId = sc.nextLine();

                    library.returnBook(loanId);
                    break;

                case 6:
                    library.displayAvailableBooks();
                    break;

                case 7:
                    library.displayIssuedBooks();
                    break;

                case 8:
                    library.displayOverdueBooks();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // BOOK MENU

    public static void bookMenu() {

        while (true) {
            System.out.println("\n--- BOOK MANAGEMENT ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Back");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    String id = sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Total Copies: ");
                    int copies = Integer.parseInt(sc.nextLine());

                    library.addBook(new Book(id, title, author, copies));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Book ID: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    id = sc.nextLine();

                    System.out.print("New Title: ");
                    title = sc.nextLine();

                    System.out.print("New Author: ");
                    author = sc.nextLine();

                    System.out.print("New Total Copies: ");
                    copies = Integer.parseInt(sc.nextLine());

                    library.updateBook(id, title, author, copies);
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    library.removeBook(sc.nextLine());
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // STUDENT MENU

    public static void studentMenu() {

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Back");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    library.addStudent(new Student(id, name, email));
                    break;

                case 2:
                    library.displayStudents();
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    library.searchStudent(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Student ID: ");
                    id = sc.nextLine();

                    System.out.print("New Name: ");
                    name = sc.nextLine();

                    System.out.print("New Email: ");
                    email = sc.nextLine();

                    library.updateStudent(id, name, email);
                    break;

                case 5:
                    System.out.print("Student ID: ");
                    library.removeStudent(sc.nextLine());
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // LIBRARIAN MENU

    public static void librarianMenu() {

        while (true) {
            System.out.println("\n--- LIBRARIAN MANAGEMENT ---");
            System.out.println("1. Add Librarian");
            System.out.println("2. View Librarians");
            System.out.println("3. Search Librarian");
            System.out.println("4. Update Librarian");
            System.out.println("5. Remove Librarian");
            System.out.println("6. Back");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Librarian ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    library.addLibrarian(new Librarian(id, name, email));
                    break;

                case 2:
                    library.displayLibrarians();
                    break;

                case 3:
                    System.out.print("Librarian ID: ");
                    library.searchLibrarian(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Librarian ID: ");
                    id = sc.nextLine();

                    System.out.print("New Name: ");
                    name = sc.nextLine();

                    System.out.print("New Email: ");
                    email = sc.nextLine();

                    library.updateLibrarian(id, name, email);
                    break;

                case 5:
                    System.out.print("Librarian ID: ");
                    library.removeLibrarian(sc.nextLine());
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
