package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.*;
import java.util.*;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Session s = new Configuration().configure()
                        .buildSessionFactory()
                        .openSession();

        Transaction t = s.beginTransaction();

        // Insert
        Invoice i = new Invoice();
        i.setName("Bill");
        i.setDate(new Date());
        i.setStatus("Paid");

        s.save(i);
        t.commit();

        // Fetch using HQL
        List<Invoice> list = s.createQuery("from Invoice").list();

        for(Invoice x : list)
        {
            System.out.println(x.getId() + " " + x.getName());
        }

        s.close();
    }
}
