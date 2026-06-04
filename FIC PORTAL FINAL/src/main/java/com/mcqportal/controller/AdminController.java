package com.mcqportal.controller;

import com.mcqportal.entity.Question;
import com.mcqportal.entity.Role;
import com.mcqportal.repository.*;
import com.mcqportal.service.CertificateService;
import com.mcqportal.service.QuestionService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private static final List<String> CATEGORIES = List.of("Cybersecurity", "Web Development", "Java", "UI/UX", "MERN Stack");

    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final QuestionService questionService;
    private final ResultRepository resultRepository;
    private final CertificateRepository certificateRepository;
    private final CertificateService certificateService;
    private final AnswerRepository answerRepository;
    private final ContactMessageRepository contactMessageRepository;

    public AdminController(UserRepository userRepository, QuestionRepository questionRepository,
                           QuestionService questionService, ResultRepository resultRepository,
                           CertificateRepository certificateRepository, CertificateService certificateService,
                           AnswerRepository answerRepository, ContactMessageRepository contactMessageRepository) {
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.questionService = questionService;
        this.resultRepository = resultRepository;
        this.certificateRepository = certificateRepository;
        this.certificateService = certificateService;
        this.answerRepository = answerRepository;
        this.contactMessageRepository = contactMessageRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalUsers", userRepository.countByRole(Role.ROLE_USER));
        model.addAttribute("totalQuestions", questionRepository.count());
        model.addAttribute("totalExams", resultRepository.count());
        model.addAttribute("totalCertificates", certificateRepository.count());
        model.addAttribute("averageScore", resultRepository.averagePercentage());
        model.addAttribute("totalMessages", contactMessageRepository.count());
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String users(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page, Model model) {
        var pageable = PageRequest.of(page, 10, Sort.by("fullname"));
        model.addAttribute("users", q.isBlank() ? userRepository.findAll(pageable) : userRepository.findByFullnameContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q, pageable));
        model.addAttribute("q", q);
        return "admin/users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) { userRepository.deleteById(id); return "redirect:/admin/users"; }

    @GetMapping("/questions")
    public String questions(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("questions", questionService.search(q, PageRequest.of(page, 10, Sort.by("id").descending())));
        model.addAttribute("q", q);
        model.addAttribute("questionForm", new Question());
        model.addAttribute("categories", CATEGORIES);
        return "admin/questions";
    }

    @GetMapping("/questions/{id}/edit")
    public String editQuestion(@PathVariable Long id, Model model) {
        model.addAttribute("questionForm", questionRepository.findById(id).orElseThrow());
        model.addAttribute("questions", questionRepository.findAll(PageRequest.of(0, 10, Sort.by("id").descending())));
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("q", "");
        return "admin/questions";
    }

    @PostMapping("/questions")
    public String saveQuestion(@ModelAttribute Question question, RedirectAttributes redirectAttributes) {
        try {
            if (question.getCategory() == null || question.getCategory().isBlank()) throw new IllegalArgumentException("Please select a category.");
            questionService.save(question);
            redirectAttributes.addFlashAttribute("success", "Question saved successfully.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/admin/questions";
    }

    @PostMapping("/questions/{id}/delete")
    public String deleteQuestion(@PathVariable Long id) { questionRepository.deleteById(id); return "redirect:/admin/questions"; }

    @GetMapping("/answer-key")
    public String answerKey(@RequestParam(defaultValue = "Cybersecurity") String category, Model model) {
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("category", category);
        model.addAttribute("questions", questionRepository.findTop50ByCategoryIgnoreCaseOrderByIdAsc(category));
        return "admin/answer-key";
    }

    @GetMapping("/answers")
    public String answers(Model model) {
        model.addAttribute("results", resultRepository.findAll(Sort.by("examDate").descending()));
        return "admin/answers";
    }

    @GetMapping("/answers/{resultId}")
    public String answerDetail(@PathVariable Long resultId, Model model) {
        var result = resultRepository.findById(resultId).orElseThrow();
        model.addAttribute("result", result);
        model.addAttribute("answers", answerRepository.findByResultOrderByQuestionIdAsc(result));
        return "admin/answer-detail";
    }

    @GetMapping("/messages")
    public String messages(Model model) {
        model.addAttribute("messages", contactMessageRepository.findAll(Sort.by("submittedAt").descending()));
        return "admin/messages";
    }

    @PostMapping("/messages/{id}/delete")
    public String deleteMessage(@PathVariable Long id) { contactMessageRepository.deleteById(id); return "redirect:/admin/messages"; }

    @GetMapping("/results")
    public String results(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page, Model model) {
        var pageable = PageRequest.of(page, 15, Sort.by("examDate").descending());
        model.addAttribute("results", q.isBlank() ? resultRepository.findAll(pageable) : resultRepository.findByUserFullnameContainingIgnoreCaseOrUserEmailContainingIgnoreCase(q, q, pageable));
        model.addAttribute("q", q);
        return "admin/results";
    }

    @GetMapping("/certificates")
    public String certificates(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page, Model model) {
        var pageable = PageRequest.of(page, 15, Sort.by("issueDate").descending());
        model.addAttribute("certificates", q.isBlank() ? certificateRepository.findAll(pageable) : certificateRepository.findByCertificateIdContainingIgnoreCaseOrStudentNameContainingIgnoreCase(q, q, pageable));
        model.addAttribute("q", q);
        return "admin/certificates";
    }

    @PostMapping("/certificates/{id}/reissue")
    public String reissue(@PathVariable Long id) { certificateService.generateForResult(certificateRepository.findById(id).orElseThrow().getResult()); return "redirect:/admin/certificates"; }

    @PostMapping("/certificates/{id}/delete")
    public String deleteCertificate(@PathVariable Long id) { certificateRepository.deleteById(id); return "redirect:/admin/certificates"; }
}
