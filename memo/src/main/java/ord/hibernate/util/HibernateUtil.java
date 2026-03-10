package ord.hibernate.util; // fixed package name from ord.hibernate.util

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.model.Student;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            // Create configuration object
            Configuration configuration = new Configuration();

            // Load hibernate.cfg.xml from src/main/resources
            configuration.configure("hibernate.cfg.xml");

            // Add annotated entity class
            configuration.addAnnotatedClass(Student.class);

            // Build SessionFactory
            sessionFactory = configuration.buildSessionFactory();

        } catch (Exception e) {
            e.printStackTrace();
            throw new ExceptionInInitializerError("SessionFactory creation failed: " + e);
        }
    }

    // Method to return SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // New helper method to directly open a session
    public static Session openSession() {
        return getSessionFactory().openSession();
    }

    // Optional: Close the SessionFactory when the application ends
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
