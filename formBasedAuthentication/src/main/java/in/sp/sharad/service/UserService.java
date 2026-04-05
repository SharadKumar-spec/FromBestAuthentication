package in.sp.sharad.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.sp.sharad.Entity.User;
import in.sp.sharad.UserDetailsImpl.UserDetailsImpl;
import in.sp.sharad.repository.UserRepository;

@Service
public class UserService implements UserDetailsService
{
	@Autowired
	private UserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		System.out.println(username);
		Optional<User> opt =repo.findByUsername(username);
		if(opt.isPresent())
		{
			User user=opt.get();
			System.out.println(user);
		
			return new UserDetailsImpl(user);
			}
		else
		{
			throw new UsernameNotFoundException("USER NOT FOUND ");
		}
		
		
	}
	
	

}
