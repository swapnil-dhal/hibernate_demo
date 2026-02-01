package com.swapnil.xyz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Handles creation of new student records in the database.
 * Demonstrates the 'C' in CRUD operations.
 */
public class StudentCreate {
    public static void main(String[] args) {

        // Create a new student entity
        students newStudent = new students();
        newStudent.setId(19);
        newStudent.setSname("alien6");
        newStudent.setAge(19);

        // Initialize Hibernate SessionFactory
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(students.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction transaction = null;

        try {
            // Begin transaction and persist the student
            transaction = session.beginTransaction();
            session.persist(newStudent);
            transaction.commit();
            System.out.println("Student created successfully: " + newStudent);

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error creating student: " + e.getMessage());
        } finally {
            session.close();
            sf.close();
        }
    }
}
