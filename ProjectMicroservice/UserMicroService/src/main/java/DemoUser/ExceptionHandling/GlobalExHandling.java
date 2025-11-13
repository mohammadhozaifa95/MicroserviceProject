package DemoUser.ExceptionHandling;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExHandling {
@ExceptionHandler(Exception.class)
public String handle(Exception e) {
	e.printStackTrace();
	System.out.println(e);
	return "Exception Occure";
	
}
}
