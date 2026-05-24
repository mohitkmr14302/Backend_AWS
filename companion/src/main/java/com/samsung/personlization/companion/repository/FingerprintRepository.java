package com.samsung.personlization.companion.repository;

import com.samsung.personlization.companion.entity.FingerprintEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FingerprintRepository
        extends JpaRepository<FingerprintEntity, Integer> {

    Optional<FingerprintEntity> findByFingerprint(String fingerprint);
}