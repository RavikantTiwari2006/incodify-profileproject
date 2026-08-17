package rkt.org.assessment2.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import rkt.org.assessment2.Entity.Role;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private String phoneNo;
    private String address;
    private String city;
    private String state;
    private String email;
    private String pinCode;
    private String photoUrl;
    private Role role;
}
