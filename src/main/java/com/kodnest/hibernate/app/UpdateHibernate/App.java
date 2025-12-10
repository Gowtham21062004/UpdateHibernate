package com.kodnest.hibernate.app.UpdateHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	Scanner Sc = new Scanner(System.in);
    	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	Session session = sessionFactory.openSession();
    	Transaction transaction =    session.beginTransaction();
    	
    	System.out.println("Enter the id to update the student");
    	int id = Sc.nextInt();
    	
    	Student ref = session.get(Student.class, id);
    	
    	if(ref!=null) {
    		System.out.println("Enter the name to update");
    		String name = Sc.next();
    		System.out.println("Enter the email to update");
    		String email = Sc.next();
    		
    		ref.setName(name);
    		ref.setEmail(email);
    		
    		session.persist(ref);
    		
    	} else {
    		System.out.println(id + " is not found int the student table..");
    	}
    	
    	transaction.commit();
    	session.close();
    	sessionFactory.close();
    	
    	Sc.close();
        System.out.println("Hello World!");
    }
}
