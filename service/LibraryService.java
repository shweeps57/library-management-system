package service;

import model.*;
import java.util.ArrayList;
import java.util.HashMap;

public class LibraryService {

    private HashMap<String, Book> books = new HashMap<>();
    private HashMap<String, Student> students = new HashMap<>();
    private HashMap<String, Librarian> librarians = new HashMap<>();
    private ArrayList<Loan> loans = new ArrayList<>();

    // BOOK MANAGEMENT

    public void addBook(Book book) {
        if (book == null || book.getBookId().isBlank()
                || book.getTitle().isBlank()
                || book.getAuthor().isBlank()
                || book.getTotalCopies() <= 0) {
            System.out.println("Invalid book details.");
            return;
        }

        if (books.containsKey(book.getBookId())) {
            System.out.println("Book already exists.");
            return;
        }

        books.put(book.getBookId(), book);
        System.out.println("Book added successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books.values()) {
            System.out.println(book.getBookId() + " | "
                    + book.getTitle() + " | "
                    + book.getAuthor() + " | "
                    + book.getAvailableCopies() + " available");
        }
    }

    public void searchBook(String id) {
        Book book = books.get(id);

        if (book == null) {
            System.out.println("Book not found.");
        } else {
            System.out.println(book.getTitle() + " by " + book.getAuthor());
        }
    }

    public void updateBook(String id, String title, String author, int copies) {
        Book book = books.get(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (title.isBlank() || author.isBlank() || copies <= 0) {
            System.out.println("Invalid details.");
            return;
        }

        int issuedCopies = book.getTotalCopies() - book.getAvailableCopies();

        if (copies < issuedCopies) {
            System.out.println("Some copies are still issued.");
            return;
        }

        book.setTitle(title);
        book.setAuthor(author);
        book.setTotalCopies(copies);

        System.out.println("Book updated successfully.");
    }

    public void removeBook(String id) {
        if (!books.containsKey(id)) {
            System.out.println("Book not found.");
            return;
        }

        for (Loan loan : loans) {
            if (loan.getBookId().equals(id) && !loan.isReturned()) {
                System.out.println("Book is currently issued.");
                return;
            }
        }

        books.remove(id);
        System.out.println("Book removed successfully.");
    }

    // STUDENT MANAGEMENT

    public void addStudent(Student student) {
        if (student == null || student.getId().isBlank()
                || student.getName().isBlank()
                || student.getEmail().isBlank()) {
            System.out.println("Invalid student details.");
            return;
        }

        if (students.containsKey(student.getId())) {
            System.out.println("Student already exists.");
            return;
        }

        students.put(student.getId(), student);
        System.out.println("Student added successfully.");
    }

    public void displayStudents() {
        for (Student student : students.values()) {
            System.out.println(student.getId() + " | "
                    + student.getName() + " | "
                    + student.getEmail());
        }
    }

    public void searchStudent(String id) {
        Student student = students.get(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student.getName() + " | " + student.getEmail());
        }
    }

    public void updateStudent(String id, String name, String email) {
        Student student = students.get(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (name.isBlank() || email.isBlank()) {
            System.out.println("Invalid details.");
            return;
        }

        student.setName(name);
        student.setEmail(email);

        System.out.println("Student updated successfully.");
    }

    public void removeStudent(String id) {
        if (!students.containsKey(id)) {
            System.out.println("Student not found.");
            return;
        }

        for (Loan loan : loans) {
            if (loan.getStudentId().equals(id) && !loan.isReturned()) {
                System.out.println("Student has an issued book.");
                return;
            }
        }

        students.remove(id);
        System.out.println("Student removed successfully.");
    }

    // LIBRARIAN MANAGEMENT

    public void addLibrarian(Librarian librarian) {
        if (librarian == null || librarian.getId().isBlank()
                || librarian.getName().isBlank()
                || librarian.getEmail().isBlank()) {
            System.out.println("Invalid librarian details.");
            return;
        }

        if (librarians.containsKey(librarian.getId())) {
            System.out.println("Librarian already exists.");
            return;
        }

        librarians.put(librarian.getId(), librarian);
        System.out.println("Librarian added successfully.");
    }

    public void displayLibrarians() {
        for (Librarian librarian : librarians.values()) {
            System.out.println(librarian.getId() + " | "
                    + librarian.getName() + " | "
                    + librarian.getEmail());
        }
    }

    public void searchLibrarian(String id) {
        Librarian librarian = librarians.get(id);

        if (librarian == null) {
            System.out.println("Librarian not found.");
        } else {
            System.out.println(librarian.getName() + " | " + librarian.getEmail());
        }
    }

    public void updateLibrarian(String id, String name, String email) {
        Librarian librarian = librarians.get(id);

        if (librarian == null) {
            System.out.println("Librarian not found.");
            return;
        }

        if (name.isBlank() || email.isBlank()) {
            System.out.println("Invalid details.");
            return;
        }

        librarian.setName(name);
        librarian.setEmail(email);

        System.out.println("Librarian updated successfully.");
    }

    public void removeLibrarian(String id) {
        if (librarians.remove(id) == null) {
            System.out.println("Librarian not found.");
        } else {
            System.out.println("Librarian removed successfully.");
        }
    }

    // ISSUE BOOK

    public void issueBook(String studentId, String bookId) {
        Student student = students.get(studentId);
        Book book = books.get(bookId);

        if (student == null || book == null) {
            System.out.println("Invalid student or book ID.");
            return;
        }

        int count = 0;

        for (Loan loan : loans) {
            if (loan.getStudentId().equals(studentId) && !loan.isReturned()) {
                count++;
            }
        }

        if (count >= 3) {
            System.out.println("Student already has 3 books.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return;
        }

        String loanId = "L" + (loans.size() + 1);

        book.issueCopy();

        Loan loan = new Loan(loanId, bookId, studentId);
        loans.add(loan);

        System.out.println("Book issued successfully.");
        System.out.println("Loan ID: " + loanId);
        System.out.println("Due Date: " + loan.getDueDate());
    }

    // RETURN BOOK

    public void returnBook(String loanId) {
        for (Loan loan : loans) {
            if (loan.getLoanId().equals(loanId)) {

                if (loan.isReturned()) {
                    System.out.println("Book already returned.");
                    return;
                }

                Book book = books.get(loan.getBookId());

                if (book == null) {
                    System.out.println("Book not found.");
                    return;
                }

                loan.markReturned();
                book.returnCopy();

                System.out.println("Book returned successfully.");
                return;
            }
        }

        System.out.println("Loan not found.");
    }

    // BOOK REPORTS

    public void displayAvailableBooks() {
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                System.out.println(book.getTitle() + " | "
                        + book.getAvailableCopies() + " copies available");
            }
        }
    }

    public void displayIssuedBooks() {
        for (Loan loan : loans) {
            if (!loan.isReturned()) {
                System.out.println("Loan: " + loan.getLoanId()
                        + " | Book: " + loan.getBookId()
                        + " | Student: " + loan.getStudentId()
                        + " | Due: " + loan.getDueDate());
            }
        }
    }

    public void displayOverdueBooks() {
        for (Loan loan : loans) {
            if (loan.isOverdue()) {
                System.out.println("Loan: " + loan.getLoanId()
                        + " | Book: " + loan.getBookId()
                        + " | Student: " + loan.getStudentId()
                        + " | Due: " + loan.getDueDate());
            }
        }
    }
}
