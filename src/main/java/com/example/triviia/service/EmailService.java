package com.example.triviia.service;


import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendContactEmail(String fullName, String email, String countryCode,
                                 String phoneNumber, String message, MultipartFile resume)
            throws MessagingException, IOException {

    	String subject = "New Candidate Applied on Career Site - " + fullName;

        String body = "Name: " + fullName + "\n"
                + "Email: " + email + "\n"
                + "Phone: " + countryCode + " " + phoneNumber + "\n"
                + "Message: " + message;

        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        helper.setFrom( "triviiawebapp@gmail.com","Triviia WebSite");// Replace with your Gmail
        helper.setTo("triviiatechnology@gmail.com");
        helper.setReplyTo(email); // Recipient
        helper.setSubject(subject);
        helper.setText(body);

        // Attach resume
        helper.addAttachment(resume.getOriginalFilename(),
                new ByteArrayResource(resume.getBytes()));

        mailSender.send(mimeMessage);
    }
}