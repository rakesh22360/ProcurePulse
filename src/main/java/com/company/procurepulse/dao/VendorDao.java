package com.company.procurepulse.dao;

import org.hibernate.Session;
import com.company.procurepulse.entity.Vendor;

public class VendorDao {

    public Vendor findByCode(Session session, String code) {
        return session.createQuery(
                "from Vendor v where v.vendorCode = :code",
                Vendor.class)
            .setParameter("code", code)
            .uniqueResult();
    }

    public void save(Session session, Vendor vendor) {
        session.save(vendor);
    }

    public void update(Session session, Vendor vendor) {
        session.update(vendor);
    }
}
