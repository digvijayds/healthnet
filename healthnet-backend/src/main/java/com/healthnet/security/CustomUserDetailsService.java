package com.healthnet.security;
import com.healthnet.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepository repo;
  public CustomUserDetailsService(UserRepository repo){ this.repo=repo; }
  @Override public UserDetails loadUserByUsername(String email){
    var u = repo.findByEmail(email).orElseThrow(()->new UsernameNotFoundException(email));
    return new User(u.getEmail(), u.getPassword(),
      List.of(new SimpleGrantedAuthority("ROLE_"+u.getRole().name())));
  }
}
