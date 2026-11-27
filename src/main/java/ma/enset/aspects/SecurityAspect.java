package ma.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclarePrecedence;

import java.util.Scanner;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
@DeclarePrecedence("ma.enset.aspects.SecurityAspect, ma.enset.aspects.LoggingAspect")
public class SecurityAspect {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    @Around("execution(* ma.enset.Application.main(..))")
    public Object secure(ProceedingJoinPoint joinPoint) throws Throwable {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            System.out.println("[SECURITY] Access granted");
            return joinPoint.proceed();
        }
        System.out.println("[SECURITY] Access denied");
        return null;
    }
}