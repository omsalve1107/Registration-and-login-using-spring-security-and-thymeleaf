package in.sp.main.services;

import org.springframework.security.core.userdetails.UserDetailsService;

import in.sp.main.entities.User;
import in.sp.main.web.dto.UserRegistrationDto;

public interface UserService extends UserDetailsService 
{
	User save(UserRegistrationDto userRegistrationDto);
}
 