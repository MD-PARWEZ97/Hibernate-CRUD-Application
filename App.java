package com.tut;

import java.io.FileInputStream;
import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) throws IOException
    {

        System.out.println("Project Started...........");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        tx.commit();

        // creating student object
        
        Student s = new Student(102,"john","Los Anglus");
        s.setId(102);
        s.setName("john");
        s.setCity("Los Anglus");

        // create Address object
        
        Address ad = new Address();
        ad.setStreet("Street_1");
        ad.setCity("Delhi");
        ad.setOpen(true);          // ✅ FIXED
        ad.setAddedDate(null);     // OK for now
        ad.setX(1230.253);
        
        
        // Reading image
        FileInputStream fis = new FileInputStream("src/main/java/BOSS Img.jpeg");
        byte[] data =new byte[fis.available()];
        fis.read(data);
        ad.setImage(data);

       

        session.save(s);
        session.save(ad);

       
        session.close();

        System.out.println(factory);
        System.out.println(factory.isClosed());
   
    }
}

