package com.kodnest.fifthPrject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter name , email of student");
       
        KodnestStudent kodneststudent = new KodnestStudent(sc.next(),sc.next());
        
        System.out.println("Enter city, street, state, zipcode");
        Address address = new Address(sc.next(),sc.next(),sc.next(),sc.next());
        
        kodneststudent.setAddress(address);
        
        // hibernate steps
        
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        session.persist(kodneststudent);
        
        transaction.commit();
        session.close();
        factory.close();
        sc.close();
        
    }
}
