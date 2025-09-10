package com.example.triviia.controller;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;

import java.nio.file.Files;
import java.nio.file.Path;

import com.example.triviia.entity.Application;
import com.example.triviia.repo.ApplicationRepository;
import com.example.triviia.service.EmailService;



@RestController
@RequestMapping("/api/apply")
@CrossOrigin(origins = "http://127.0.0.1:5501", allowCredentials = "true")
public class ApplicationController {

    @Autowired
    private ApplicationRepository repository;

    @Autowired
    private EmailService emailService; // Inject EmailService

    // Get application by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getApplicationById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Submit application (with file upload)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> submitApplication(
        @RequestParam String fullName,
        @RequestParam String email,
        @RequestParam String countryCode,
        @RequestParam String phoneNumber,
        @RequestParam String message,
        @RequestPart MultipartFile resume
    ) throws IOException {

        // ✅ Validate only PDF allowed
        if (!"application/pdf".equals(resume.getContentType())) {
            return ResponseEntity.badRequest().body("Only PDF resumes allowed");
        }

        // ✅ Generate unique filename
        String safeFilename = Paths.get(resume.getOriginalFilename()).getFileName().toString();
        String uniqueName = UUID.randomUUID() + "_" + safeFilename;

        // ✅ Save file in /tmp/uploads
        Path uploadPath = Paths.get(System.getProperty("java.io.tmpdir"), "uploads", uniqueName);
        Files.createDirectories(uploadPath.getParent());
        resume.transferTo(uploadPath);

        // ✅ Save in DB
        Application app = new Application();
        app.setFullName(fullName);
        app.setEmail(email);
        app.setCountryCode(countryCode);
        app.setPhoneNumber(phoneNumber);
        app.setMessage(message);
        app.setResumeFileName(uniqueName);
        app.setResumeFileType(resume.getContentType());
        app.setResumeFileSize(resume.getSize());
        repository.save(app);

        // ✅ Send email with attachment
        try {
            emailService.sendContactEmail(fullName, email, countryCode, phoneNumber, message, resume);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Application saved but failed to send email: " + e.getMessage());
        }

        return ResponseEntity.ok("Application submitted successfully and email sent!");
    }
}
