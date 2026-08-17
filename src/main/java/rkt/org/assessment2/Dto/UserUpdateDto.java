package rkt.org.assessment2.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserUpdateDto {
    private String name;
    private String phoneNo;
    private String address;
    private String city;
    private String email;
    private String state;
    private String pinCode;
    private String photoUrl;


}