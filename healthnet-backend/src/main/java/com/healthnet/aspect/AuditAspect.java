package com.healthnet.aspect;
import com.healthnet.entity.AuditLog;
import com.healthnet.repository.AuditLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import java.lang.reflect.Method;
import java.util.Arrays;

@Aspect
@Component
public class AuditAspect {
  private final AuditLogRepository repo;
  public AuditAspect(AuditLogRepository r){ this.repo=r; }

  @Pointcut("within(com.healthnet.controller..*)")
  public void controllerMethods() {}

  @AfterReturning(pointcut = "controllerMethods()", returning = "result")
  public void logAction(JoinPoint joinPoint, Object result) {
    Method method = getMethod(joinPoint);
    if (method == null) return;

    String action = "";
    if (method.isAnnotationPresent(PostMapping.class)) action = "CREATE";
    else if (method.isAnnotationPresent(PutMapping.class)) action = "UPDATE";
    else if (method.isAnnotationPresent(PatchMapping.class)) action = "PATCH";
    else if (method.isAnnotationPresent(DeleteMapping.class)) action = "DELETE";

    if (!action.isEmpty()) {
      AuditLog log = new AuditLog();
      var auth = SecurityContextHolder.getContext().getAuthentication();
      log.setUsername(auth != null ? auth.getName() : "ANONYMOUS");
      log.setAction(action);
      log.setTarget(joinPoint.getSignature().getDeclaringType().getSimpleName() + "." + joinPoint.getSignature().getName());
      log.setDetails(Arrays.toString(joinPoint.getArgs()));
      repo.save(log);
    }
  }

  private Method getMethod(JoinPoint jp) {
    String name = jp.getSignature().getName();
    Object[] args = jp.getArgs();
    for (Method m : jp.getSignature().getDeclaringType().getDeclaredMethods()) {
      if (m.getName().equals(name) && m.getParameterCount() == args.length) return m;
    }
    return null;
  }
}
