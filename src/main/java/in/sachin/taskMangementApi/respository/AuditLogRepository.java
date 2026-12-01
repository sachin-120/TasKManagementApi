package in.sachin.taskMangementApi.respository;

import in.sachin.taskMangementApi.entity.AuditLogs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLogs,Long> {
}
