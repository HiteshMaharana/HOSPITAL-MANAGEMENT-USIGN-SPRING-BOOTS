package com.libraflow.dao;

import com.libraflow.model.Member;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class MemberDAO {

    public Member save(Member member) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(member);
            tx.commit();
            return member;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error saving member: " + e.getMessage(), e);
        }
    }

    public Member update(Member member) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(member);
            tx.commit();
            return member;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error updating member: " + e.getMessage(), e);
        }
    }

    public Optional<Member> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Member.class, id));
        }
    }

    public Optional<Member> findByMemberId(String memberId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Member> q = session.createQuery(
                    "FROM Member m WHERE m.memberId = :mid", Member.class);
            q.setParameter("mid", memberId);
            return q.uniqueResultOptional();
        }
    }

    public Optional<Member> findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Member> q = session.createQuery(
                    "FROM Member m WHERE m.email = :email", Member.class);
            q.setParameter("email", email);
            return q.uniqueResultOptional();
        }
    }

    public List<Member> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Member ORDER BY name", Member.class).list();
        }
    }

    public List<Member> findActive() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Member m WHERE m.active = true ORDER BY m.name", Member.class).list();
        }
    }

    public List<Member> searchByName(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Member> q = session.createQuery(
                    "FROM Member m WHERE LOWER(m.name) LIKE :kw OR m.memberId LIKE :kw ORDER BY m.name",
                    Member.class);
            q.setParameter("kw", "%" + keyword.toLowerCase() + "%");
            return q.list();
        }
    }

    public long countTotal() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery("SELECT COUNT(m) FROM Member m").uniqueResult();
        }
    }

    public long countActive() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery(
                    "SELECT COUNT(m) FROM Member m WHERE m.active = true").uniqueResult();
        }
    }

    public String generateMemberId() {
        long count = countTotal();
        return String.format("LF%04d", count + 1);
    }
}
