package com.libraflow.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "issued_books")
public class IssuedBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "return_date")
    private LocalDate returnDate;

    @Column(name = "returned")
    private boolean returned;

    @Column(name = "fine_amount")
    private double fineAmount;

    @Column(name = "fine_paid")
    private boolean finePaid;

    private static final double FINE_PER_DAY = 2.0;
    private static final int LOAN_DAYS = 14;

    // Constructors
    public IssuedBook() {
        this.issueDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(LOAN_DAYS);
        this.returned = false;
        this.fineAmount = 0.0;
        this.finePaid = false;
    }

    public IssuedBook(Book book, Member member) {
        this();
        this.book = book;
        this.member = member;
    }

    // Fine Calculation
    public double calculateFine() {
        if (returned) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            return overdueDays > 0 ? overdueDays * FINE_PER_DAY : 0;
        } else {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
            return overdueDays > 0 ? overdueDays * FINE_PER_DAY : 0;
        }
    }

    public boolean isOverdue() {
        if (returned) return false;
        return LocalDate.now().isAfter(dueDate);
    }

    public long getDaysOverdue() {
        if (!isOverdue()) return 0;
        return ChronoUnit.DAYS.between(dueDate, LocalDate.now());
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }

    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public double getFineAmount() { return fineAmount; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }

    public boolean isFinePaid() { return finePaid; }
    public void setFinePaid(boolean finePaid) { this.finePaid = finePaid; }

    @Override
    public String toString() {
        return String.format("IssuedBook{id=%d, book='%s', member='%s', due=%s, returned=%b}",
                id, book.getTitle(), member.getName(), dueDate, returned);
    }
}
