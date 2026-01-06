package com.company.procurepulse.dao;

import java.math.BigDecimal;

import org.hibernate.Session;
import com.company.procurepulse.entity.Payment;

public class PaymentDao {

    public void save(Session session, Payment payment) {
        session.save(payment);
    }

    public BigDecimal totalPaidForInvoice(Session session, Long invoiceId) {
        return session.createQuery(
                "select coalesce(sum(p.paidAmount),0) from Payment p where p.invoice.id = :id",
                BigDecimal.class)
                .setParameter("id", invoiceId)
                .uniqueResult();
    }
}
