package com.example.Online_Appointment_System.controller;

import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.service.AppointmentService;
import com.example.Online_Appointment_System.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/api/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private UserService userService;

    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute("appointment") Appointment appointment, Authentication authentication) {
        String email = authentication.getName();
        User patient = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        User doctor = userService.findById(appointment.getDoctor().getId());
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus(Appointment.Status.PENDING);
        appointmentService.bookAppointment(appointment);
        return "redirect:/api/appointments/appointments";
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatient(@PathVariable Long patientId) {
        User patient = userService.findById(patientId);
        List<Appointment> appointments = appointmentService.getAppointmentsByPatient(patient);
        return ResponseEntity.ok(appointments);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctor(@PathVariable Long doctorId) {
        User doctor = userService.findById(doctorId);
        List<Appointment> appointments = appointmentService.getAppointmentsByDoctor(doctor);
        return ResponseEntity.ok(appointments);
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam Appointment.Status status) {
        appointmentService.updateAppointmentStatus(id, status);
        return "redirect:/api/appointments/appointments";
    }

    @GetMapping("/appointments")
    public String viewAppointments(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        List<Appointment> appointments;
        if (user.getRole() == User.Role.ADMIN) {
            appointments = appointmentService.getAllAppointments();
        } else if (user.getRole() == User.Role.PATIENT) {
            appointments = appointmentService.getAppointmentsByPatient(user);
        } else {
            appointments = appointmentService.getAppointmentsByDoctor(user);
        }
        List<User> doctors = userService.findByRole(User.Role.DOCTOR);
        model.addAttribute("appointments", appointments);
        model.addAttribute("user", user);
        model.addAttribute("doctors", doctors);
        return "appointments";
    }
}
