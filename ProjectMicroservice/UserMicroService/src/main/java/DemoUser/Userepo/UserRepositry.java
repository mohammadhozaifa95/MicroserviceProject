package DemoUser.Userepo;

import org.springframework.data.jpa.repository.JpaRepository;

import DemoUser.model.User;

public interface UserRepositry extends JpaRepository<User, String>{

}
