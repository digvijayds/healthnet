package com.healthnet.service;
import com.healthnet.entity.RefreshToken;
import java.util.Optional;

public interface RefreshTokenService {
  RefreshToken createRefreshToken(String email);
  RefreshToken verifyExpiration(RefreshToken token);
  Optional<RefreshToken> findByToken(String token);
  void deleteByEmail(String email);
}
