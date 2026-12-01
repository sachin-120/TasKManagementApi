package in.sachin.taskMangementApi.Aop;

import in.sachin.taskMangementApi.entity.AuditLogs;
import in.sachin.taskMangementApi.service.AuditService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditAspect{

    private AuditService auditService;

    public AuditAspect(AuditService auditService){
        this.auditService=auditService;
    }


    @Pointcut("@annotation(in.sachin.taskMangementApi.annotation.TrackExecution)")
    public void trackExecutionMethod() {
    }

    @Around("trackExecutionMethod()")
    public Object trackExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        long start=System.currentTimeMillis();

        System.out.println("========== AOP EXECUTED ==========");

        Object result=null;
        String status="SUCCESS";
        String details="Methods Executed Successfully";

        try{
            result=joinPoint.proceed();
            return result;
        }
        catch(Throwable ex){
            status="FAILED";
            details= ex.getMessage();

            throw ex;
        }
        finally {
            long end = System.currentTimeMillis();
            long duration = end - start;

            AuditLogs auditLogs = new AuditLogs();

            auditLogs.setOperation(joinPoint.getSignature().getName());
            auditLogs.setExecutionTimeMs(duration);
            auditLogs.setStatus(status);
            auditLogs.setTimestamp(LocalDateTime.now());
            auditLogs.setDetails(details);

            auditService.saveAuditLog(auditLogs);
        }


    }



}