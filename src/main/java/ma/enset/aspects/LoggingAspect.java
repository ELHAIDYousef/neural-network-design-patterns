package ma.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
public class LoggingAspect {
    private int depth = 0;

    @Around("execution(* ma.enset..*.*(..)) && !within(ma.enset.aspects..*) && !execution(* get*(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("[LOG] " + "  ".repeat(depth) + joinPoint.getSignature().toShortString());
        depth++;
        try {
            return joinPoint.proceed();
        } finally {
            depth--;
        }
    }
}