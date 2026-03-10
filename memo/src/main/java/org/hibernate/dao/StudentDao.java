package org.hibernate.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.model.Student;
import org.hibernate.query.Query;

import ord.hibernate.util.HibernateUtil;

import java.util.List;
public class StudentDao {

    // ===== CREATE =====
    public Student saveStudent(Student student) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.openSession()) {
            transaction = session.beginTransaction();
            session.save(student);
            transaction.commit();
            return student;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return null;
        }
    }

    // ===== READ by ID =====
    public Student getStudentById(long id) {
        Transaction transaction = null;
        Student student = null;
        try (Session session = HibernateUtil.openSession()) {
            transaction = session.beginTransaction();
            student = session.get(Student.class, id);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return student;
    }

    // ===== UPDATE =====
    public Student updateStudent(Student student) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.openSession()) {
            transaction = session.beginTransaction();
            session.update(student);
            transaction.commit();
            return student;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return null;
        }
    }

    // ===== DELETE =====
    public boolean deleteStudent(Student student) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.openSession()) {
            transaction = session.beginTransaction();
            session.delete(student);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // ===== GET ALL =====
    public List<Student> getAllStudents() {
        Transaction transaction = null;
        List<Student> students = null;
        try (Session session = HibernateUtil.openSession()) {
            transaction = session.beginTransaction();
            students = session.createQuery("from Student", Student.class).list();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return students;
    }
    
    //---------HQL Learn Select Statement-----------------------
    public List<Student> getAllStudentHQL(){
    	Session session=HibernateUtil.openSession();
    	Transaction t=session.beginTransaction();
    	String hql="FROM Student";
    	Query<Student> query=session.createQuery(hql,Student.class);
    	List<Student> students=query.list();
    	t.commit();
    	session.close();
    	return students;
    	
    }
    //updateHql
    public int updateEmailById(long id, String newEmail) {

        Transaction transaction = null;
        int rows = 0;

        try (Session session = HibernateUtil.openSession()) {
            transaction = session.beginTransaction();

            String hql = "UPDATE Student SET email = :email WHERE id = :id";

            Query query = session.createQuery(hql);
            query.setParameter("email", newEmail);
            query.setParameter("id", id);

            rows = query.executeUpdate();

            session.clear(); // ⭐ VERY IMPORTANT ⭐

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return rows;
    }

}
