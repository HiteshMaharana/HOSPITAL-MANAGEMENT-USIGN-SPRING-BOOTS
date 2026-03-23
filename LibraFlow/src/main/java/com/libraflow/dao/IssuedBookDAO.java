package com.libraflow.dao;

import com.libraflow.model.IssuedBook;
import com.libraflow.model.Member;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class IssuedBookDAO {

    public IssuedBook save(IssuedBook issuedBook) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(issuedBook);
            tx.commit();
            return issuedBook;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error saving issued book: " + e.getMessage(), e);
        }
    }

    public IssuedBook update(IssuedBook issuedBook) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(issuedBook);
            tx.commit();
            return issuedBook;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error updating issued book: " + e.getMessage(), e);
        }
    }

    public Optional<IssuedBook> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(IssuedBook.class, id));
        }
    }

    public List<IssuedBook> findAllActive() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM IssuedBook ib WHERE ib.returned = false ORDER BY ib.dueDate", IssuedBook.class).list();
        }
    }

    public List<IssuedBook> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM IssuedBook ORDER BY issueDate DESC", IssuedBook.class).list();
        }
    }

    public List<IssuedBook> findOverdue() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM IssuedBook ib WHERE ib.returned = false AND ib.dueDate < CURRENT_DATE ORDER BY ib.dueDate",
                    IssuedBook.class).list();
        }
    }

    public List<IssuedBook> findByMember(Member member) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<IssuedBook> q = session.createQuery(
                    "FROM IssuedBook ib WHERE ib.member = :member ORDER BY ib.issueDate DESC",
                    IssuedBook.class);
            q.setParameter("member", member);
            return q.list();
        }
    }

    public Optional<IssuedBook> findActiveByBookAndMember(Long bookId, Long memberId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<IssuedBook> q = session.createQuery(
                    "FROM IssuedBook ib WHERE ib.book.id = :bid AND ib.member.id = :mid AND ib.returned = false",
                    IssuedBook.class);
            q.setParameter("bid", bookId);
            q.setParameter("mid", memberId);
            return q.uniqueResultOptional();
        }
    }

    public long countActive() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery(
                    "SELECT COUNT(ib) FROM IssuedBook ib WHERE ib.returned = false").uniqueResult();
        }
    }

    public long countOverdue() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery(
                    "SELECT COUNT(ib) FROM IssuedBook ib WHERE ib.returned = false AND ib.dueDate < CURRENT_DATE").uniqueResult();
        }
    }
}
