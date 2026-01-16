package org.sample;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import org.hibernate.*;
public class App 
{
    public static void main( String[] args )
    {
        Student s1=new Student();
        s1.setrollno(26);
        s1.setsName("Rajani");
        s1.setsMarks(20);
          
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(org.sample.Student.class);
//        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory sf= new Configuration()
        		.addAnnotatedClass(org.sample.Student.class)
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();                        //cfg.buildSessionFactory();
        
        Session session=sf.openSession();
        
        Transaction transaction=session.beginTransaction();
        
        session.persist(s1);
        
        transaction.commit();
        session.close();
        sf.close();
        
        System.out.println(s1);
    }
    
}
