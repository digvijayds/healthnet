package com.healthnet.config;
import com.healthnet.entity.User;
import com.healthnet.enums.Role;
import com.healthnet.enums.Status;
import com.healthnet.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {
  @Bean CommandLineRunner seed(UserRepository repo, PasswordEncoder enc){
    return args -> {
      seedUser(repo,enc,"admin@healthnet.gov","Admin@123","Admin User",Role.ADMIN);
      seedUser(repo,enc,"doctor@healthnet.gov","Doctor@123","Dr. Smith",Role.DOCTOR);
      seedUser(repo,enc,"epi@healthnet.gov","Epi@123","Epi Watcher",Role.EPIDEMIOLOGIST);
      seedUser(repo,enc,"compliance@healthnet.gov","Comp@123","Compliance Officer",Role.COMPLIANCE_OFFICER);
      seedUser(repo,enc,"auditor@healthnet.gov","Audit@123","Gov Auditor",Role.AUDITOR);
      seedUser(repo,enc,"citizen@healthnet.gov","Citizen@123","John Citizen",Role.CITIZEN);
    };
  }
  private void seedUser(UserRepository r, PasswordEncoder e, String email, String pw, String name, Role role){
    if (!r.existsByEmail(email)){
      User user = new User();
      user.setEmail(email);
      // Seed helper hashes the plaintext password before saving.
      // This mirrors the normal registration flow and keeps the demo data secure.
      user.setPassword(e.encode(pw));
      user.setFullName(name);
      user.setRole(role);
      user.setStatus(Status.ACTIVE);
      r.save(user);
    }
  }
}
