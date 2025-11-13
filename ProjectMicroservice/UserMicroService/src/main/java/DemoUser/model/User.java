package DemoUser.model;


import java.util.Optional;

import DemoUser.dto.Hotel;
import DemoUser.dto.Rating;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
@Id
private String userId;
private String userName;
private String email;
private String about;
@Transient
private Hotel hotel;
@Transient
private Rating rating;
}
