package com.swapnil.xyz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Handles deletion of student records from the database.
 * Demonstrates the 'D' in CRUD operations.
 */
public class StudentDelete {
    public static void main(String[] args) {

        int studentId = 7;

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(students.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction transaction = null;

        try {
            // Fetch student to delete
            students studentToDelete = session.find(students.class, studentId);

            if (studentToDelete != null) {
                transaction = session.beginTransaction();
                session.remove(studentToDelete); // or session.delete()
                transaction.commit();

                System.out.println("Student deleted successfully with ID: " + studentId);
            } else {
                System.out.println("Student not found for deletion.");
            }

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting student: " + e.getMessage());
        } finally {
            session.close();
            sf.close();
        }
    }
}
