package com.samsung.personlization.companion.controller;

import com.samsung.personlization.companion.entity.FingerprintEntity;
import com.samsung.personlization.companion.service.FingerprintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fingerprints")
public class FingerprintController {

    @Autowired
    private FingerprintService fingerprintService;

    @PostMapping
    public FingerprintEntity createFingerprint(
    @RequestBody FingerprintEntity fingerprintEntity) {

        return fingerprintService.createFingerprint(fingerprintEntity);
    }

    @PutMapping("/{fingerprint}")
    public FingerprintEntity updateFingerprint(
            @PathVariable String fingerprint,
            @RequestBody FingerprintEntity fingerprintEntity) {

        return fingerprintService
                .updateFingerprint(fingerprint, fingerprintEntity);
    }

    @DeleteMapping("/{fingerprint}")
    public String deleteFingerprint(
            @PathVariable String fingerprint) {

        return fingerprintService
                .deleteFingerprint(fingerprint);
    }
}