package rkt.org.assessment2.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import rkt.org.assessment2.Dto.UserRequestDto;
import rkt.org.assessment2.Dto.UserResponseDto;
import rkt.org.assessment2.Dto.UserUpdateDto;
import rkt.org.assessment2.Entity.Role;
import rkt.org.assessment2.Entity.User;
import rkt.org.assessment2.Repository.UserRepository;

import java.io.IOException;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FileService fileService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponseDto registerUser(UserRequestDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_USER);
        User savedUser = userRepository.save(user);
        return mapTodto(savedUser);
    }

    public UserResponseDto updateMyProfile(String email, UserUpdateDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(dto.getName());
        user.setPhoneNo(dto.getPhoneNo());
        user.setAddress(dto.getAddress());
        user.setCity(dto.getCity());
        user.setState(dto.getState());
        user.setPinCode(dto.getPinCode());
        User updatedUser = userRepository.save(user);
        return mapTodto(updatedUser);
    }

    public UserResponseDto getMyProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapTodto(user);
    }

    public UserResponseDto uploadProfilePhoto(String email, MultipartFile file) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        try {
            String fileName = fileService.uploadPhoto(
                    file,
                    "uploads/profile",
                    user.getId()
            );
            user.setPhotoUrl("/uploads/profile/" + fileName);
            User updatedUser = userRepository.save(user);
            return mapTodto(updatedUser);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload profile photo");
        }
    }

    private UserResponseDto mapTodto(User user){
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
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
