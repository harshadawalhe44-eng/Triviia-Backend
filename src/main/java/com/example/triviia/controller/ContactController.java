package com.example.triviia.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.triviia.dto.ContactRequest;
import com.example.triviia.service.ContactService;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://127.0.0.1:5502", allowCredentials = "true") // Allow cross-origin requests from your frontend
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ResponseEntity<ResponseMessage> submitContact(@RequestBody ContactRequest request) {
        try {
            contactService.processContact(request);

            // Always return JSON object
            return ResponseEntity.ok(new ResponseMessage("Contact received and email sent successfully!"));
        } catch (Exception e) {
            // Always return JSON error
            return ResponseEntity.status(500).body(new ResponseMessage("Submission failed: " + e.getMessage()));
        }
    }


    // Inner class to wrap messages in JSON
    public static class ResponseMessage {
        private String message;

        public ResponseMessage(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
