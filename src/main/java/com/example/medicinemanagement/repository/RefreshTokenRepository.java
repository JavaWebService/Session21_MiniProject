package com.example.medicinemanagement.repository;

import com.example.medicinemanagement.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    @Query("select token from RefreshToken token join fetch token.user where token.token = :tokenValue")
    Optional<RefreshToken> findByToken(@Param("tokenValue") String tokenValue);

    @Modifying
    @Query("update RefreshToken token set token.revoked = true where token.user.id = :userId and token.revoked = false")
    int revokeAllByUserId(@Param("userId") Long userId);
}
