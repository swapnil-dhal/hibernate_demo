package com.swapnil.xyz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class mappingDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(emp.class)
                .addAnnotatedClass(laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        laptop l1 = new laptop();
        l1.setBrand("Dell");
        l1.setLid(4);
        l1.setModel("ThinkPad");
        l1.setRam(16);

//        laptop l2 = new laptop();
//        l2.setBrand("Lenovo");
//        l2.setLid(2);
//        l2.setModel("LOQ");
//        l2.setRam(16);
//
//        laptop l3 = new laptop();
//        l3.setBrand("Acer");
//        l3.setLid(3);
//        l3.setModel("Nitro V");
//        l3.setRam(16);



//        emp e1 = new emp();
//        e1.setAid(98);
//        e1.setName("nilswap");
//        e1.setTech("cpp");


//        emp e2 = new emp();
//        e2.setAid(99);
//        e2.setName("swapnil");
//        e2.setTech("java");
//
//
//        emp e3 = new emp();
//        e3.setAid(100);
//        e3.setName("shruti");
//        e3.setTech("python");

//        e1.setLaptops(Arrays.asList(l1,l2));
//        e2.setLaptops(Arrays.asList(l1,l2));
//        e3.setLaptops(Arrays.asList(l3));


        try {
            Transaction transaction = session.beginTransaction();

            laptop l2 = session.find(laptop.class,1);
            System.out.println(l2);
            laptop l3 = session.find(laptop.class,1);
            System.out.println(l3);

            //2nd session
            Session session1 = sf.openSession();
            laptop l4 = session1.find(laptop.class,1);
            session1.close();
        } catch (Exception e) {
            System.out.println("Transaction failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
            sf.close();

        }
    }
}
