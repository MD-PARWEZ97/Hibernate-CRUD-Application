package com.tut;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FatchData_Student {
	public static void main(String[] args) {
		
		Configuration cfg=new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session =factory.openSession();
		
		Student s=session.get(Student.class, 105);
		System.out.println("Student name is  using get():"+s);
		
		
		Student s1=session.load(Student.class, 102);
		System.out.println("Student name using load: "+s1);
		System.out.println("Student city: "+s1.getCity());
		
		session.clear();
	}
}
