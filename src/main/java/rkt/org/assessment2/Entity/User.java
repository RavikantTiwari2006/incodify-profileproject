package rkt.org.assessment2.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phoneNo;
    private String address;
    private String city;
    private String state;
    private String pinCode;
    private String photoUrl;
    @Enumerated(EnumType.STRING)
    private Role role;

}
