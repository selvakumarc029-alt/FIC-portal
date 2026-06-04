package com.mcqportal.controller;

import com.mcqportal.entity.ContactMessage;
import com.mcqportal.repository.CertificateRepository;
import com.mcqportal.repository.ContactMessageRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {
    private final CertificateRepository certificateRepository;
    private final ContactMessageRepository contactMessageRepository;

    public HomeController(CertificateRepository certificateRepository, ContactMessageRepository contactMessageRepository) {
        this.certificateRepository = certificateRepository;
        this.contactMessageRepository = contactMessageRepository;
    }

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/about")
    public String about() { return "about"; }

    @GetMapping("/contact")
    public String contact() { return "contact"; }

    @PostMapping("/contact")
    public String sendContact(@RequestParam String name, @RequestParam String email,
                              @RequestParam String message, RedirectAttributes redirectAttributes) {
        ContactMessage contact = new ContactMessage();
        contact.setName(name.trim());
        contact.setEmail(email.trim().toLowerCase());
        contact.setMessage(message.trim());
        contactMessageRepository.save(contact);
        redirectAttributes.addFlashAttribute("success", "Your message was sent successfully.");
        return "redirect:/contact";
    }

    @GetMapping("/verify")
    public String verify(@RequestParam(required = false) String certificateId, Model model) {
        if (certificateId != null && !certificateId.isBlank()) {
            certificateRepository.findByCertificateId(certificateId.trim())
                    .ifPresentOrElse(certificate -> model.addAttribute("certificate", certificate),
                            () -> model.addAttribute("notFound", true));
        }
        return "certificates/verify";
    }
}
