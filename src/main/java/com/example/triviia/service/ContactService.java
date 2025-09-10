package com.example.triviia.service;

import com.example.triviia.dto.ContactRequest;
import com.example.triviia.entity.Contact;
import com.example.triviia.repo.ContactRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;

@Service
public class ContactService {

    private final ContactRepository contactRepository;
    private final JavaMailSender mailSender;

    @Autowired
    public ContactService(ContactRepository contactRepository, JavaMailSender mailSender) {
        this.contactRepository = contactRepository;
        this.mailSender = mailSender;
    }

    public void processContact(ContactRequest request) {
        // Save to database
        Contact contact = new Contact();
        contact.setName(request.getName());
        contact.setEmail(request.getEmail());
        contact.setProject(request.getProject());
        contact.setMessage(request.getMessage());
        contactRepository.save(contact);

        // Prepare email subject and body
        String fullName = request.getName();
        String email = request.getEmail();
      
        String messageText = request.getMessage();

        String subject = "New Contact on Site - " + fullName;

        String body = "Name: " + fullName + "\n"
                    + "Email: " + email + "\n"
                    + "Message: " + messageText;

        // Send email notification with display name
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "utf-8");

            helper.setTo("triviiatechnology@gmail.com");
            helper.setFrom(new InternetAddress("triviiawebapp@gmail.com", "Triviia WebSite")); // ✅ With display name
            helper.setSubject(subject);
            message.setText(body);
            helper.setReplyTo(email);

            mailSender.send(message);
        } catch (MessagingException | UnsupportedEncodingException e) {
            e.printStackTrace();
            // Optionally handle/log the error
        }
    }
}
