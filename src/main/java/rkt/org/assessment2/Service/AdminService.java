package rkt.org.assessment2.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rkt.org.assessment2.Entity.Role;
import rkt.org.assessment2.Entity.User;
import rkt.org.assessment2.Repository.UserRepository;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createManager(String password, String email) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(
                passwordEncoder.encode(password)
        );
        user.setRole(Role.ROLE_MANAGER);
        return userRepository.save(user);
    }

    public User createUser(String email,String password) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("email already exists");
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(
                passwordEncoder.encode(password)
        );
        user.setRole(Role.ROLE_USER);
        return userRepository.save(user);
    }
}
