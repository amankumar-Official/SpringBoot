package SpringAOP.logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {

    @Before("execution(public void SpringAOP.service.UserService.login())")
    public void loggingAdvice1() {
        System.out.println("Before advice for login is executed");
    }

    @After("execution(public void SpringAOP.service.UserService.login())")
    public void loggingAdvice2() {
        System.out.println("Running after Advice for login");
    }

    @Around("execution(public void SpringAOP.service.UserService.logout())")
    public Object loggingAdvice3(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("Before invoking logout");

        Object obj = joinPoint.proceed();

        System.out.println("After invoking logout");

        return obj;
    }

    @AfterThrowing("execution(public void SpringAOP.service.UserService.logout())")
    public void loggingAdvice4() {
        System.out.println("Exception thrown in logout method");
    }

    @AfterReturning("execution(public void SpringAOP.service.UserService.logout())")
    public void loggingAdvice5() {
        System.out.println("After returning advice for logout is run");
    }

    @Pointcut("execution(public * SpringAOP.service.UserService.*(..))")
    public void loginPointcut() {
    }

    @Pointcut("execution(public * SpringAOP.service.UserService.*(..))")
    public void loginPointcut1() {
    }

    @Before("loginPointcut() || loginPointcut1()")
    public void loggingAdvice6() {
        System.out.println("Before advice using pointcut is executed");
    }
}
