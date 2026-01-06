package com.company.procurepulse.dao;

import org.hibernate.Session;
import com.company.procurepulse.entity.AuditLog;

public class AuditLogDao {

    public void save(Session session, AuditLog log) {
        session.save(log);
    }
}
