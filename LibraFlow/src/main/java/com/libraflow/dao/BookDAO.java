package com.libraflow.dao;

import com.libraflow.model.Book;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class BookDAO {

    public Book save(Book book) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(book);
            tx.commit();
            return book;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error saving book: " + e.getMessage(), e);
        }
    }

    public Book update(Book book) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(book);
            tx.commit();
            return book;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error updating book: " + e.getMessage(), e);
        }
    }

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Book book = session.get(Book.class, id);
            if (book != null) session.delete(book);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error deleting book: " + e.getMessage(), e);
        }
    }

    public Optional<Book> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Book.class, id));
        }
    }

    public Optional<Book> findByIsbn(String isbn) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Book> query = session.createQuery(
                    "FROM Book b WHERE b.isbn = :isbn", Book.class);
            query.setParameter("isbn", isbn);
            return query.uniqueResultOptional();
        }
    }

    public List<Book> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Book ORDER BY title", Book.class).list();
        }
    }

    public List<Book> findAvailable() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Book b WHERE b.availableCopies > 0 ORDER BY b.title", Book.class).list();
        }
    }

    public List<Book> searchByTitle(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Book> q = session.createQuery(
                    "FROM Book b WHERE LOWER(b.title) LIKE :kw OR LOWER(b.author) LIKE :kw ORDER BY b.title",
                    Book.class);
            q.setParameter("kw", "%" + keyword.toLowerCase() + "%");
            return q.list();
        }
    }

    public List<Book> findByCategory(String category) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Book> q = session.createQuery(
                    "FROM Book b WHERE b.category = :cat ORDER BY b.title", Book.class);
            q.setParameter("cat", category);
            return q.list();
        }
    }

    public long countTotal() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery("SELECT COUNT(b) FROM Book b").uniqueResult();
        }
    }

    public long countAvailable() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery(
                    "SELECT COUNT(b) FROM Book b WHERE b.availableCopies > 0").uniqueResult();
        }
    }
}
