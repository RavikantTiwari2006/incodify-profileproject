package rkt.org.assessment2.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rkt.org.assessment2.Dto.UserResponseDto;
import rkt.org.assessment2.Entity.Role;
import rkt.org.assessment2.Entity.User;
import rkt.org.assessment2.Repository.UserRepository;
import rkt.org.assessment2.Entity.Role;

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

    public UserResponseDto updateUserRole(Long id, Role role) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (role == Role.ROLE_ADMIN) {
            throw new RuntimeException("Admin role cannot be assigned");
        }
        user.setRole(role);
        User updatedUser = userRepository.save(user);
        return mapToDto(updatedUser);
    }
    private UserResponseDto mapToDto(User user) {
        UserResponseDto dto = new UserResponseDto();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNo(user.getPhoneNo());
        dto.setAddress(user.getAddress());
        dto.setCity(user.getCity());
        dto.setState(user.getState());
        dto.setPinCode(user.getPinCode());
        dto.setPhotoUrl(user.getPhotoUrl());
        dto.setRole(user.getRole());

        return dto;
    }
}
