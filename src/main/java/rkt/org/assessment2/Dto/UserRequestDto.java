package rkt.org.assessment2.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import rkt.org.assessment2.Entity.Role;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserRequestDto {

        private String name;
        private String password;
        private String phoneNo;
        private String email;
        private String address;
        private String city;
        private String state;
        private String pinCode;
        private Role role;

}
