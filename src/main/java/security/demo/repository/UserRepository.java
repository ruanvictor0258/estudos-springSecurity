package security.demo.repository;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import security.demo.user.Usuario;

public interface UserRepository extends JpaRepository<Usuario, Long> {
    UserDetails  findByLogin(String login);
}
