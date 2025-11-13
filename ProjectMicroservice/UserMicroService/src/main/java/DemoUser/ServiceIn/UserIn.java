package DemoUser.ServiceIn;

import java.util.List;
import java.util.Optional;

import DemoUser.dto.UserRequestDto;
import DemoUser.model.User;

public interface UserIn {

public User saveUser(UserRequestDto userRequestDto);

public List<User> getAllUser();


public User getById(String id);

public User updateUser(String id,User newUser);

public void deleteById(String id);

public void deleteAll();
}
