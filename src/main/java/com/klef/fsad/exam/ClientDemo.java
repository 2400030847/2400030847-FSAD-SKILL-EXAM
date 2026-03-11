package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args)
    {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Vehicle v = new Vehicle(
                "Car",
                "Four Wheeler Vehicle",
                new Date(),
                "Available"
        );

        session.save(v);

        tx.commit();

        System.out.println("Vehicle Inserted Successfully");

        Transaction tx2 = session.beginTransaction();

        Vehicle v2 = session.get(Vehicle.class,1);

        v2.setName("Updated Car");
        v2.setStatus("Sold");

        session.update(v2);

        tx2.commit();

        System.out.println("Vehicle Updated Successfully");

        session.close();
        factory.close();
    }
}