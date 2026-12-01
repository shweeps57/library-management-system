package model;

import java.time.LocalDate;

public class Loan {

    private String loanId;
    private String bookId;
    private String studentId;

    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(String loanId, String bookId, String studentId) {
        this.loanId = loanId;
        this.bookId = bookId;
        this.studentId = studentId;

        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(14);
        this.returnDate = null;
    }

    public String getLoanId() {
        return loanId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getStudentId() {
        return studentId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned() {
        if (isReturned()) {
            throw new IllegalStateException("Book already returned");
        }

        returnDate = LocalDate.now();
    }

    public boolean isOverdue() {
        return !isReturned() && dueDate.isBefore(LocalDate.now());
    }
}
