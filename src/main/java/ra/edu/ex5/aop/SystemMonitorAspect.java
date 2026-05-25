package ra.edu.ex5.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class SystemMonitorAspect {
    @AfterThrowing(pointcut = "within(ra.edu.ex5.service.*)", throwing = "ex")
    public void handleException(JoinPoint joinPoint, Throwable ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String requestId = MDC.get("requestId");
        log.error("[{}] - [{}.{}] - Error: [{}]", requestId, className, methodName, ex.getMessage());
    }
}

