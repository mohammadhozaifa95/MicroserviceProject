package DemoUser.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {
	   private String userId;
	    private String userName;
	    private String email;
	    private String about;
	    private Rating rating; 
	}


