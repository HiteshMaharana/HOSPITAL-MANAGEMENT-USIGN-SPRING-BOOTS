package com.libraflow.service;

import com.libraflow.dao.BookDAO;
import com.libraflow.dao.IssuedBookDAO;
import com.libraflow.dao.MemberDAO;
import com.libraflow.model.Book;
import com.libraflow.model.IssuedBook;
import com.libraflow.model.Member;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class LibraryService {

    private final BookDAO bookDAO = new BookDAO();
    private final MemberDAO memberDAO = new MemberDAO();
    private final IssuedBookDAO issuedBookDAO = new IssuedBookDAO();

    // ─── BOOK OPERATIONS ─────────────────────────────────────────────────────

    public Book addBook(String title, String author, String isbn, String category,
                        String publisher, Integer year, int copies) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Book title cannot be empty.");
        if (isbn != null && !isbn.trim().isEmpty()) {
            if (bookDAO.findByIsbn(isbn.trim()).isPresent())
                throw new IllegalStateException("A book with ISBN " + isbn + " already exists.");
        }
        Book book = new Book(title.trim(), author.trim(), isbn, category, publisher, year, copies);
        return bookDAO.save(book);
    }

    public List<Book> getAllBooks() {
        return bookDAO.findAll();
    }

    public List<Book> getAvailableBooks() {
        return bookDAO.findAvailable();
    }

    public List<Book> searchBooks(String keyword) {
        return bookDAO.searchByTitle(keyword);
    }

    public Optional<Book> getBookById(Long id) {
        return bookDAO.findById(id);
    }

    // ─── MEMBER OPERATIONS ───────────────────────────────────────────────────

    public Member registerMember(String name, String email, String phone, String address) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Member name cannot be empty.");
        if (email != null && !email.trim().isEmpty()) {
            if (memberDAO.findByEmail(email.trim()).isPresent())
                throw new IllegalStateException("A member with email " + email + " already exists.");
        }
        String memberId = memberDAO.generateMemberId();
        Member member = new Member(memberId, name.trim(), email, phone, address);
        return memberDAO.save(member);
    }

    public List<Member> getAllMembers() {
        return memberDAO.findAll();
    }

    public List<Member> searchMembers(String keyword) {
        return memberDAO.searchByName(keyword);
    }

    public Optional<Member> getMemberByMemberId(String memberId) {
        return memberDAO.findByMemberId(memberId);
    }

    // ─── ISSUE OPERATIONS ────────────────────────────────────────────────────

    public IssuedBook issueBook(Long bookId, String memberId) {
        Book book = bookDAO.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + bookId));
        Member member = memberDAO.findByMemberId(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found with ID: " + memberId));

        if (!book.isAvailable())
            throw new IllegalStateException("Book '" + book.getTitle() + "' is not available.");
        if (!member.isActive())
            throw new IllegalStateException("Member account is inactive.");
        if (member.getActiveIssuedCount() >= 3)
            throw new IllegalStateException("Member has reached the maximum limit of 3 issued books.");

        // Decrement available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookDAO.update(book);

        IssuedBook issuedBook = new IssuedBook(book, member);
        return issuedBookDAO.save(issuedBook);
    }

    public IssuedBook returnBook(Long issueId) {
        IssuedBook issuedBook = issuedBookDAO.findById(issueId)
                .orElseThrow(() -> new IllegalArgumentException("Issue record not found with ID: " + issueId));

        if (issuedBook.isReturned())
            throw new IllegalStateException("This book has already been returned.");

        // Calculate fine
        double fine = issuedBook.calculateFine();
        issuedBook.setFineAmount(fine);
        issuedBook.setReturned(true);
        issuedBook.setReturnDate(LocalDate.now());

        // Increment available copies
        Book book = issuedBook.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookDAO.update(book);

        return issuedBookDAO.update(issuedBook);
    }

    public List<IssuedBook> getAllActiveIssues() {
        return issuedBookDAO.findAllActive();
    }

    public List<IssuedBook> getAllIssues() {
        return issuedBookDAO.findAll();
    }

    public List<IssuedBook> getOverdueBooks() {
        return issuedBookDAO.findOverdue();
    }

    // ─── STATISTICS ──────────────────────────────────────────────────────────

    public long getTotalBooks() { return bookDAO.countTotal(); }
    public long getAvailableBookCount() { return bookDAO.countAvailable(); }
    public long getTotalMembers() { return memberDAO.countTotal(); }
    public long getActiveMembers() { return memberDAO.countActive(); }
    public long getActiveIssues() { return issuedBookDAO.countActive(); }
    public long getOverdueCount() { return issuedBookDAO.countOverdue(); }
}
