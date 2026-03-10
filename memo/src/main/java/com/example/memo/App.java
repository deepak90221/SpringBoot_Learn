package com.example.memo;

import org.hibernate.dao.StudentDao;
import org.hibernate.model.Student;
import ord.hibernate.util.HibernateUtil;

import java.util.List;

public class App {

    public static void main(String[] args) {

        System.out.println("Starting Hibernate CRUD Test...");

        StudentDao dao = new StudentDao();

        // ===== CREATE =====
        Student s1 = new Student();
        s1.setFirstName("Deepak");
        s1.setLastName("Jose");
        s1.setEmail("francis@example.com");

        dao.saveStudent(s1);
        System.out.println("Saved student ID: " + s1.getId());

        // ===== READ =====
        Student s2 = dao.getStudentById(s1.getId());
        System.out.println(
                "Fetched student: " +
                s2.getFirstName() + " " +
                s2.getLastName() + ", Email: " +
                s2.getEmail()
        );

        // ===== UPDATE =====
        s2.setEmail("francis.jose@example.com");
        dao.updateStudent(s2);
        System.out.println("Updated email: " + s2.getEmail());

        // ===== GET ALL (Criteria / Session) =====
        List<Student> students = dao.getAllStudents();
        System.out.println("Total students in DB: " + students.size());

        // ===== HQL SELECT =====
        System.out.println("Students using HQL:");
        List<Student> students1 = dao.getAllStudentHQL();
        for (Student s : students1) {
            System.out.println(
                    s.getFirstName() + " " +
                    s.getLastName() + " - " +
                    s.getEmail()
            );
        }
        
        // ===== HQL UPDATE =====
        int rows = dao.updateEmailById(
                s1.getId(),
                "updated.hql@example.com"
        );

        System.out.println("HQL rows updated: " + rows);

        // ===== FORCE DB FETCH (new session) =====
        Student updated = dao.getStudentById(s1.getId());
        System.out.println(
                "After HQL Update: " +
                updated.getEmail()
        );

        // ===== DELETE =====
        boolean deleted = dao.deleteStudent(s2);
        System.out.println("Deleted student: " + deleted);

        // ===== Close Hibernate =====
        HibernateUtil.shutdown();

        System.out.println("Hibernate CRUD Test Completed.");
    }
}
