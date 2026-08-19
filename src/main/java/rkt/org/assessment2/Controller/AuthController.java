package rkt.org.assessment2.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.assessment2.Dto.LoginRequestDto;
import rkt.org.assessment2.Dto.UserRequestDto;
import rkt.org.assessment2.Dto.UserResponseDto;
import rkt.org.assessment2.Service.AuthService;
import rkt.org.assessment2.Service.UserService;

@RestController
    @RequestMapping("/api/auth")
    public class AuthController {

        @Autowired
        private AuthService authService;

        @Autowired
        private UserService userService;

        @PostMapping("/register")
        public ResponseEntity<UserResponseDto> register(
                @RequestBody UserRequestDto dto) {

            return ResponseEntity.ok(
                    userService.registerUser(dto)
            );
        }

        @PostMapping("/login")
        public ResponseEntity<String> login(
                @RequestBody LoginRequestDto dto) {
            authService.loginUser(
                    dto.getEmail(),
                    dto.getPassword()
            );
            return ResponseEntity.ok("Login successful");
        }
    }