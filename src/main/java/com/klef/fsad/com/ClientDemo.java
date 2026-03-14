package com.klef.fsad.exam;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Booking.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction t = session.beginTransaction();

        Booking b1 = new Booking(1,"Sai","2026-03-14","Confirmed");
        Booking b2 = new Booking(2,"Ravi","2026-03-15","Pending");

        session.save(b1);
        session.save(b2);

        t.commit();

        Query q = session.createQuery("from Booking");

        List<Booking> list = q.list();

        for(Booking b : list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus());
        }

        session.close();
        sf.close();
    }
}