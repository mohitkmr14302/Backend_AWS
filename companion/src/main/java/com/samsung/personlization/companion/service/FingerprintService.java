package com.samsung.personlization.companion.service;

import com.samsung.personlization.companion.entity.FingerprintEntity;
import com.samsung.personlization.companion.repository.FingerprintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FingerprintService {

    @Autowired
    private FingerprintRepository fingerprintRepository;

    public FingerprintEntity createFingerprint(FingerprintEntity fingerprintEntity) {

        fingerprintEntity.setIsDeleted(false);

        return fingerprintRepository.save(fingerprintEntity);
    }

    public FingerprintEntity updateFingerprint(
            String fingerprint,
            FingerprintEntity updatedEntity) {

        Optional<FingerprintEntity> optionalFingerprint =
                fingerprintRepository.findByFingerprint(fingerprint);

        if (optionalFingerprint.isPresent()) {

            FingerprintEntity existingFingerprint =
                    optionalFingerprint.get();

            existingFingerprint.setSyncedTime(
                    updatedEntity.getSyncedTime());

            existingFingerprint.setUploader(
                    updatedEntity.getUploader());

            existingFingerprint.setDownloader(
                    updatedEntity.getDownloader());

            existingFingerprint.setUploadedTime(
                    updatedEntity.getUploadedTime());

            return fingerprintRepository.save(existingFingerprint);
        }

        return null;
    }

    public String deleteFingerprint(String fingerprint) {

        Optional<FingerprintEntity> optionalFingerprint =
                fingerprintRepository.findByFingerprint(fingerprint);

        if (optionalFingerprint.isPresent()) {

            FingerprintEntity fingerprintEntity =
                    optionalFingerprint.get();

            fingerprintEntity.setIsDeleted(true);

            fingerprintRepository.save(fingerprintEntity);

            return "Fingerprint soft deleted successfully";
        }

        return "Fingerprint not found";
    }
}