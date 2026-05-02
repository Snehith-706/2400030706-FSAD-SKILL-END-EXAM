package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Library lib = new Library(
                "Java Programming",
                "Complete Java Guide",
                new Date(),
                "Available"
        );

        session.save(lib);
        tx.commit();
        session.close();

        System.out.println("Record Inserted Successfully!");

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        int deleteId = 1;
        Library obj = session2.get(Library.class, deleteId);

        if (obj != null) {
            session2.delete(obj);
            System.out.println("Record Deleted Successfully!");
        } else {
            System.out.println("Record Not Found!");
        }

        tx2.commit();
        session2.close();
    }
}
