package com.healthnet.service.impl;
import com.healthnet.entity.RefreshToken;
import com.healthnet.exception.ApiException;
import com.healthnet.repository.RefreshTokenRepository;
import com.healthnet.repository.UserRepository;
import com.healthnet.service.RefreshTokenService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {
  private final RefreshTokenRepository repo;
  private final UserRepository users;
  public RefreshTokenServiceImpl(RefreshTokenRepository r, UserRepository u){ this.repo=r; this.users=u; }

  @Override @Transactional
  public RefreshToken createRefreshToken(String email) {
    var u = users.findByEmail(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User"));
    
    RefreshToken rt = repo.findByUser(u).orElse(new RefreshToken());
    rt.setUser(u);
    rt.setToken(UUID.randomUUID().toString());
    rt.setExpiryDate(Instant.now().plusSeconds(604800)); // 7 days
    return repo.save(rt);
  }

  @Override
  public RefreshToken verifyExpiration(RefreshToken token) {
    if (token.getExpiryDate().isBefore(Instant.now())) {
      repo.delete(token);
      throw new ApiException(HttpStatus.UNAUTHORIZED, "Refresh token expired");
    }
    return token;
  }

  @Override public Optional<RefreshToken> findByToken(String token) { return repo.findByToken(token); }

  @Override @Transactional
  public void deleteByEmail(String email) {
    users.findByEmail(email).ifPresent(repo::deleteByUser);
  }
}
