package in.sp.main.services;

import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Role;
import in.sp.main.entities.User;
import in.sp.main.repository.UserRepository;
import in.sp.main.web.dto.UserRegistrationDto;

@Service
public class UserServiceImpl implements UserService
{
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	public UserServiceImpl(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@Override
	public User save(UserRegistrationDto registrationDto)
	{
		User user = new User(registrationDto.getFirstName(),
					registrationDto.getLastName(),
					registrationDto.getEmail(),
					passwordEncoder.encode(registrationDto.getPassword()),
					Arrays.asList(new Role("Role_USER")));
		
		return userRepository.save(user);
	}
	
	@Override
	public UserDetails loadUserByUsername(String username)
	        throws UsernameNotFoundException {

	    System.out.println("Login Email = " + username);

	    User user = userRepository.findByEmail(username);

	    if (user == null) {
	        throw new UsernameNotFoundException(
	                "Invalid Username or Password");
	    }

	    return new org.springframework.security.core.userdetails.User(
	            user.getEmail(),
	            user.getPassword(),
	            user.getRoles().stream()
	                    .map(role -> new SimpleGrantedAuthority(role.getName()))
	                    .collect(Collectors.toList())
	    );
	}
	
}
