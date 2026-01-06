package com.company.procurepulse.dao;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import com.company.procurepulse.entity.Invoice;

public class InvoiceDao {

    public void save(Session session, Invoice invoice) {
        session.save(invoice);
    }

    public Invoice findByInvoiceNo(Session session, String invoiceNo) {
        return session.createQuery(
                "from Invoice i where i.invoiceNo = :no", Invoice.class)
                .setParameter("no", invoiceNo)
                .uniqueResult();
    }

    public List<Invoice> findOverdueInvoices(Session session, LocalDate today) {
        return session.createQuery(
                "from Invoice i where i.dueDate < :today and i.status not in ('PAID','CANCELLED')",
                Invoice.class)
                .setParameter("today", today)
                .getResultList();
    }
}
