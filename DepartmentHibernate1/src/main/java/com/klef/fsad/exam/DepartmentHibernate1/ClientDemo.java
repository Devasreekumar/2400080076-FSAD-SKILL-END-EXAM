package com.klef.fsad.exam.DepartmentHibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Department d = new Department();
        d.setName("CSE");
        d.setDescription("Computer Science");

        session.persist(d);

        // DELETE BY ID
        Department d1 = session.get(Department.class, 1);
        if (d1 != null) {
            session.remove(d1);
        }

        tx.commit();
        session.close();
        sf.close();
    }
}