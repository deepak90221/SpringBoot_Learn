package com.mapping.HibernateMap;

import org.hibernate.Session;
import org.hibernate.Transaction;

import org.hibernatemapping.model.Employee;
import org.hibernatemapping.model.Student;
import org.hibernatemapping.util.HibernateMappingUtil;

public class App {

    public static void main(String[] args) {

        Session session = HibernateMappingUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = new Student("Deepak", "CSIT");
        Employee e = new Employee("Rahul", 50000);

        session.save(s);
        session.save(e);

        tx.commit();
        session.close();

        System.out.println("Data saved successfully");
    }
}
