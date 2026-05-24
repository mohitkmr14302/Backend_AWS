package com.samsung.personlization.companion.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "fingerprints")
public class FingerprintEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String fingerprint;

    private Long syncedTime;

    @ElementCollection
    private List<String> uploader;

    @ElementCollection
    private List<String> downloader;

    private Long uploadedTime;

    @Column(name = "is_deleted")
    private Boolean isDeleted;

    public FingerprintEntity() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public Long getSyncedTime() {
        return syncedTime;
    }

    public void setSyncedTime(Long syncedTime) {
        this.syncedTime = syncedTime;
    }

    public List<String> getUploader() {
        return uploader;
    }

    public void setUploader(List<String> uploader) {
        this.uploader = uploader;
    }

    public List<String> getDownloader() {
        return downloader;
    }

    public void setDownloader(List<String> downloader) {
        this.downloader = downloader;
    }

    public Long getUploadedTime() {
        return uploadedTime;
    }

    public void setUploadedTime(Long uploadedTime) {
        this.uploadedTime = uploadedTime;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean deleted) {
        isDeleted = deleted;
    }
}