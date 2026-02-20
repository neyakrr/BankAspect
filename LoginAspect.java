package p1;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class LoginAspect {
	
	@Before("execution(* p3.*.*(..))")
	public void checkLogin(JoinPoint joinPoint) {
		
		Object[] args = joinPoint.getArgs();
		String username = (String) args[0];
		
		if(!p2.userstore.USERS.contains(username)) {
			throw new RuntimeException("Login failed !" + username);
		}
		
		System.out.println("Login successful for user: "+ username);
		
	}

}
