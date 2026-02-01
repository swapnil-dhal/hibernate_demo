package com.swapnil.xyz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Handles updating existing student records in the database.
 * Demonstrates the 'U' in CRUD operations.
 */
public class StudentUpdate {
    public static void main(String[] args) {

        int studentId = 12;

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(students.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction transaction = null;

        try {
            // Fetch existing student
            students existingStudent = session.find(students.class, studentId);

            if (existingStudent != null) {
                // Update student details
                existingStudent.setSname("alien_updated");
                existingStudent.setAge(20);

                // Merge changes to database
                transaction = session.beginTransaction();
                session.merge(existingStudent);
                transaction.commit();

                System.out.println("Student updated successfully: " + existingStudent);
            } else {
                System.out.println("Student not found for update.");
            }

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating student: " + e.getMessage());
        } finally {
            session.close();
            sf.close();
        }
    }
}
