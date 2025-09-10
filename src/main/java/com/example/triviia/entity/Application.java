package com.example.triviia.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "applications")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String countryCode;
    private String phoneNumber;

    private String resumeFileName;
    private String resumeFileType;
    private long resumeFileSize;

    @Column(length = 2048)
    private String message;

    private LocalDateTime submittedAt = LocalDateTime.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getResumeFileName() {
		return resumeFileName;
	}

	public void setResumeFileName(String resumeFileName) {
		this.resumeFileName = resumeFileName;
	}

	public String getResumeFileType() {
		return resumeFileType;
	}

	public void setResumeFileType(String resumeFileType) {
		this.resumeFileType = resumeFileType;
	}

	public long getResumeFileSize() {
		return resumeFileSize;
	}

	public void setResumeFileSize(long resumeFileSize) {
		this.resumeFileSize = resumeFileSize;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(LocalDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

	public Application(Long id, String fullName, String email, String countryCode, String phoneNumber,
			String resumeFileName, String resumeFileType, long resumeFileSize, String message,
			LocalDateTime submittedAt) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.email = email;
		this.countryCode = countryCode;
		this.phoneNumber = phoneNumber;
		this.resumeFileName = resumeFileName;
		this.resumeFileType = resumeFileType;
		this.resumeFileSize = resumeFileSize;
		this.message = message;
		this.submittedAt = submittedAt;
	}

	public Application() {}
	@Override
	public String toString() {
		return "Application [id=" + id + ", fullName=" + fullName + ", email=" + email + ", countryCode=" + countryCode
				+ ", phoneNumber=" + phoneNumber + ", resumeFileName=" + resumeFileName + ", resumeFileType="
				+ resumeFileType + ", resumeFileSize=" + resumeFileSize + ", message=" + message + ", submittedAt="
				+ submittedAt + "]";
	}
    
    
}
