package rkt.org.assessment2.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.assessment2.Dto.LoginRequestDto;
import rkt.org.assessment2.Service.AuthService;



    @RestController
    @RequestMapping("/api/auth")
    public class AuthController {

        @Autowired
        private AuthService authService;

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