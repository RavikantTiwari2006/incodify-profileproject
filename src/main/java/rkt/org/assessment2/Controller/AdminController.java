package rkt.org.assessment2.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.assessment2.Dto.CreateAccountDto;
import rkt.org.assessment2.Entity.Role;
import rkt.org.assessment2.Entity.User;
import rkt.org.assessment2.Service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @PostMapping("/users")
    public ResponseEntity<?> createUser(
            @RequestBody CreateAccountDto dto) {
        User user = adminService.createUser(
                dto.getEmail(),
                dto.getPassword());
        return ResponseEntity.ok("User created successfully");
    }
    @PutMapping("/users/{id}/role")
    public ResponseEntity<?> updateUserRole(
            @PathVariable Long id,
            @RequestParam Role role) {

        return ResponseEntity.ok(adminService.updateUserRole(id, role));
    }

    @PostMapping("/managers")
    public ResponseEntity<?> createManager(
            @RequestBody CreateAccountDto dto) {

        User manager = adminService.createManager(
                dto.getEmail(),
                dto.getPassword()
        );

        return ResponseEntity.ok(
                "Manager created successfully"
        );
    }
}