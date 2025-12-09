package com.example.Online_Appointment_System.controller;

import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.service.ConsultationService;
import com.example.Online_Appointment_System.service.AppointmentService;
import com.example.Online_Appointment_System.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/api/consultations")
public class ConsultationController {
    @Autowired
    private ConsultationService consultationService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private UserService userService;

    @PostMapping("/start")
    public ResponseEntity<Consultation> startConsultation(@RequestBody Consultation consultation) {
        Consultation savedConsultation = consultationService.startConsultation(consultation);
        return ResponseEntity.ok(savedConsultation);
    }

    @PostMapping("/start/{appointmentId}")
    public String startConsultation(@PathVariable Long appointmentId, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        Appointment appointment = appointmentService.getAppointmentById(appointmentId);
        if (appointment.getDoctor().equals(user)) {
            Consultation existingConsultation = consultationService.getConsultationByAppointment(appointment);
            if (existingConsultation != null) {
                // Update status from PENDING to ACTIVE
                if (existingConsultation.getStatus() == Consultation.Status.PENDING) {
                    existingConsultation.setStatus(Consultation.Status.ACTIVE);
                    consultationService.startConsultation(existingConsultation);
                }
                return "redirect:/consultation/" + existingConsultation.getId();
            }
        }
        return "redirect:/api/consultations/consultations";
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Consultation> getConsultationByAppointment(@PathVariable Long appointmentId) {
        Appointment appointment = appointmentService.updateAppointmentStatus(appointmentId, Appointment.Status.CONFIRMED); // Assuming status update
        Consultation consultation = consultationService.getConsultationByAppointment(appointment);
        return ResponseEntity.ok(consultation);
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam Consultation.Status status) {
        consultationService.updateConsultationStatus(id, status);
        return "redirect:/api/consultations/consultations";
    }

    @GetMapping("/consultations")
    public String viewConsultations(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        List<Consultation> consultations;
        if (user.getRole() == User.Role.ADMIN) {
            consultations = consultationService.getAllConsultations();
        } else {
            consultations = consultationService.getConsultationsByUser(user);
        }
        model.addAttribute("consultations", consultations);
        model.addAttribute("user", user);
        return "consultations";
    }
}
