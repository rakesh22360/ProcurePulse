package com.company.procurepulse.service;

import java.time.LocalDate;
import java.time.LocalDateTime;


import org.hibernate.Session;
import org.hibernate.Transaction;

import com.company.procurepulse.config.HibernateUtil;
import com.company.procurepulse.dao.AuditLogDao;
import com.company.procurepulse.dao.VendorDao;
import com.company.procurepulse.entity.AuditLog;
import com.company.procurepulse.entity.Vendor;

public class VendorService {

	public void createVendor(String vendorCode, String name, String actor) {

	    Transaction tx = null;
	    Session session = null;

	    try {
	        session = HibernateUtil.getSessionFactory().openSession();
	        tx = session.beginTransaction();

	        VendorDao vendorDao = new VendorDao();
	        AuditLogDao auditDao = new AuditLogDao();

	        Vendor existing = vendorDao.findByCode(session, vendorCode);
	        if (existing != null) {
	            throw new RuntimeException("Vendor code already exists");
	        }

	        Vendor vendor = new Vendor();
	        vendor.setVendorCode(vendorCode);
	        vendor.setName(name);
	        vendor.setStatus("ACTIVE");
	        vendor.setCreatedOn(LocalDateTime.now());

	        vendorDao.save(session, vendor);

	        AuditLog log = new AuditLog(
	                "Vendor",
	                vendor.getId(),
	                "VENDOR_CREATED",
	                actor,
	                LocalDateTime.now(),
	                "Vendor onboarded"
	        );

	        auditDao.save(session, log);

	        tx.commit();
	        System.out.println("✅ Vendor created successfully");

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();   // ✅ safe now
	        }
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.close(); // ✅ close manually
	        }
	    }
	}
	public void updateVendor(String vendorCode,
            String email,
            String phone,
            String gstin,
            String actor) {
Transaction tx = null;

try (Session session = HibernateUtil.getSessionFactory().openSession()) {

tx = session.beginTransaction();

VendorDao vendorDao = new VendorDao();
AuditLogDao auditDao = new AuditLogDao();

Vendor vendor = vendorDao.findByCode(session, vendorCode);
if (vendor == null) {
throw new RuntimeException("Vendor not found");
}

if (email != null && !email.isBlank())
vendor.setEmail(email);

if (phone != null && !phone.isBlank())
vendor.setPhone(phone);

if (gstin != null && !gstin.isBlank())
vendor.setGstin(gstin);

AuditLog log = new AuditLog(
   "Vendor",
   vendor.getId(),
   "VENDOR_UPDATED",
   actor,
   java.time.LocalDateTime.now(),
   "Vendor details updated"
);

auditDao.save(session, log);

tx.commit();
System.out.println("✅ Vendor updated successfully");

} catch (Exception e) {
if (tx != null) tx.rollback();
e.printStackTrace();
}
}

}
