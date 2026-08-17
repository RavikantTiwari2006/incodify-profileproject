package rkt.org.assessment2.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import rkt.org.assessment2.Dto.UserResponseDto;
import rkt.org.assessment2.Dto.UserUpdateDto;
import rkt.org.assessment2.Service.UserService;

@RestController
@RequestMapping("/api/profile")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public ResponseEntity<UserResponseDto> getMyProfile(@AuthenticationPrincipal UserDetails userDetails){
    return new ResponseEntity<>(userService.getMyProfile(userDetails.getUsername()), HttpStatus.FOUND);
    }
    @PutMapping
    public ResponseEntity<UserResponseDto> updateProfile(@AuthenticationPrincipal UserDetails userDetails,@RequestBody UserUpdateDto dto){
        return ResponseEntity.ok(userService.updateMyProfile(userDetails.getUsername(),dto));
    }
    @PostMapping("/photo")
    public ResponseEntity<UserResponseDto> uploadPhoto(@AuthenticationPrincipal UserDetails userDetails , @RequestParam("Photo")MultipartFile photo){
        return ResponseEntity.ok(userService.uploadProfilePhoto(userDetails.getUsername(), photo));
    }
}
