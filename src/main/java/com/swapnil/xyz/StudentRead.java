package com.swapnil.xyz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Handles fetching/reading student records from the database.
 * Demonstrates the 'R' in CRUD operations.
 */
public class StudentRead {
    public static void main(String[] args) {

        int studentId = 12; // ID of student to fetch

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(students.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        try {
            // Fetch student by primary key (ID)
            students fetchedStudent = session.find(students.class, studentId);

            if (fetchedStudent != null) {
                System.out.println("Student found: " + fetchedStudent);
            } else {
                System.out.println("No student found with ID: " + studentId);
            }

        } catch (Exception e) {
            System.err.println("Error reading student: " + e.getMessage());
        } finally {
            session.close();
            sf.close();
        }
    }
}
