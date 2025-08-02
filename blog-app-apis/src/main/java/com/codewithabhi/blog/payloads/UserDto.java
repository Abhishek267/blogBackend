package com.codewithabhi.blog.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
	
	private int id;
	
	@NotBlank(message = "Name can not be blank")
	@Size(min = 4, message = "User name require atleast 4 letters")
	private String name;
	
	
	@Email(message = "Invalid E-mail id, please enter a valid one")
	private String email;
	
	@NotEmpty(message = "Password can not be empty")
	@Size(min = 4, max = 10, message = "Password must be between 3 to 10 characters")
	private String password;
	
	@NotNull
	private String about;

}
