package DemoUser.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import DemoUser.ServiceIn.UserImpl;
import DemoUser.dto.UserRequestDto;
import DemoUser.model.User;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/api")
public class Usercontroller {
 Logger log=LoggerFactory.getLogger(Usercontroller.class);
@Autowired
private UserImpl userImpl;

@PostMapping("/save")
public ResponseEntity<User> saveAllUser(@RequestBody UserRequestDto userRequestDto) {
    User savedUser = userImpl.saveUser(userRequestDto);
    return ResponseEntity.ok(savedUser);
}

@GetMapping("/getAll")
public List<User> getAll(){
return userImpl.getAllUser();	
}

@GetMapping("/getById/{id}")
//@CircuitBreaker(name = "userating", fallbackMethod = "userFallBack")
//@Retry(name ="userating-retry" ,fallbackMethod = "userFallBack")
@RateLimiter(name ="userServiceLimiter",fallbackMethod ="userFallBack")
public ResponseEntity<User> getById(@PathVariable("id") String id) {
    System.out.println("Hello");
    User user = userImpl.getById(id);
    return ResponseEntity.ok(user);
}

public ResponseEntity<User> userFallBack(String id, Throwable e) {
	 log.info("🔥 RateLimiter fallback triggered! Message: {}", e.getMessage());
    User user = new User();
    user.setAbout("Service temporarily unavailable (Fallback response)");
    user.setEmail("sakina@gmail.com");
    user.setUserName("Huzaifa");
    return ResponseEntity.ok(user);
}



@PutMapping("/update/{id}")
public User updatUser(@PathVariable("id") String id,@RequestBody User userUpdate ) {
return	userImpl.updateUser(id, userUpdate);		
}
@DeleteMapping("/delete/{id}")
public void deleteById(@PathVariable("id") String id) {
  userImpl.deleteById(id);	
}
@DeleteMapping("/deleteAll")
public void deleteAll() {
	userImpl.deleteAll();
}
}
