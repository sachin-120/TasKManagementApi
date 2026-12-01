package in.sachin.taskMangementApi.service;

import in.sachin.taskMangementApi.entity.AuditLogs;
import in.sachin.taskMangementApi.respository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository){
        this.auditLogRepository=auditLogRepository;
    }

    public AuditLogs saveAuditLog(AuditLogs auditLogs){
        return auditLogRepository.save(auditLogs);
    }

}