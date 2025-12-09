package com.example.Online_Appointment_System.controller;

import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.service.ConsultationService;
import com.example.Online_Appointment_System.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebRTCController {

    @Autowired
    private ConsultationService consultationService;

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/consultation/{id}")
    public String consultationRoom(@PathVariable Long id, Model model, Authentication authentication) {
        try {
            Consultation consultation = consultationService.getConsultationById(id);
            model.addAttribute("consultation", consultation);
            model.addAttribute("userEmail", authentication.getName());
            return "consultation-room";
        } catch (RuntimeException e) {
            return "redirect:/api/appointments/appointments?error=Consultation not found";
        }
    }

    @GetMapping("/consultation/appointment/{appointmentId}")
    public String consultationRoomByAppointment(@PathVariable Long appointmentId, Model model, Authentication authentication) {
        Appointment appointment = appointmentService.getAppointmentById(appointmentId);
        Consultation consultation = consultationService.getConsultationByAppointment(appointment);
        if (consultation == null) {
            // Consultation not started yet, redirect back to appointments with message
            return "redirect:/api/appointments/appointments?error=Consultation not started yet";
        }
        return "redirect:/consultation/" + consultation.getId();
    }

    @MessageMapping("/signal")
    @SendTo("/topic/signal")
    public String handleSignal(@Payload String signal) {
        return signal;
    }
}
