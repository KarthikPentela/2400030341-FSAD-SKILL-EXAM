package com.klef.fsad.exam;

import java.util.List;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
public static void main(String[] args)
{

SessionFactory factory = new Configuration().configure().buildSessionFactory();
Session session = factory.openSession();

Transaction tx = session.beginTransaction();

/* Insert Record */
Invoice inv1 = new Invoice("Laptop","2026-03-10","Paid");
Invoice inv2 = new Invoice("Mobile","2026-03-11","Pending");

session.save(inv1);
session.save(inv2);

tx.commit();

/* HQL Query without WHERE clause */

Session session2 = factory.openSession();

Query q = session2.createQuery("from Invoice");

List<Invoice> list = q.list();

for(Invoice i : list)
{
System.out.println(i.getId()+" "+i.getName()+" "+i.getDate()+" "+i.getStatus());
}

session2.close();
factory.close();

}
}