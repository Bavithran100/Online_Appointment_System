package com.example.Online_Appointment_System.controller;

import com.example.Online_Appointment_System.model.entity.Feedback;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.service.FeedbackService;
import com.example.Online_Appointment_System.service.AppointmentService;
import com.example.Online_Appointment_System.service.UserService;
import com.example.Online_Appointment_System.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private UserService userService;
    @Autowired
    private ConsultationService consultationService;

    @PostMapping("/submit")
    public ResponseEntity<Feedback> submitFeedback(@RequestBody Feedback feedback) {
        Feedback savedFeedback = feedbackService.submitFeedback(feedback);
        return ResponseEntity.ok(savedFeedback);
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<List<Feedback>> getFeedbackByAppointment(@PathVariable Long appointmentId) {
        Appointment appointment = appointmentService.updateAppointmentStatus(appointmentId, Appointment.Status.COMPLETED); // Assuming status update
        List<Feedback> feedbacks = feedbackService.getFeedbackByAppointment(appointment);
        return ResponseEntity.ok(feedbacks);
    }

    @GetMapping("/feedback")
    public String viewFeedbackForm(Model model, Authentication authentication, @RequestParam(required = false) Long consultationId) {
        String email = authentication.getName();
        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        model.addAttribute("user", user);
        model.addAttribute("consultationId", consultationId);

        // If user is admin, show all feedback
        if (user.getRole() == User.Role.ADMIN) {
            List<Feedback> allFeedback = feedbackService.getAllFeedback();
            model.addAttribute("allFeedback", allFeedback);
        }

        return "feedback";
    }

    @PostMapping("/submit-feedback")
    public String submitFeedbackForm(@ModelAttribute Feedback feedback, Authentication authentication, @RequestParam(required = false) Long consultationId) {
        String email = authentication.getName();
        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        feedback.setPatient(user);
        if (consultationId != null) {
            Consultation consultation = consultationService.getConsultationById(consultationId);
            feedback.setAppointment(consultation.getAppointment());
        }
        feedbackService.submitFeedback(feedback);
        return "redirect:/api/consultations/consultations";
    }
}
