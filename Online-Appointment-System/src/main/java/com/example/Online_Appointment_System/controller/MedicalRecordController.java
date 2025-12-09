package com.example.Online_Appointment_System.controller;

import com.example.Online_Appointment_System.model.entity.MedicalRecord;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.service.MedicalRecordService;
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
@RequestMapping("/api/medical-records")
public class MedicalRecordController {
    @Autowired
    private MedicalRecordService medicalRecordService;
    @Autowired
    private UserService userService;
    @Autowired
    private ConsultationService consultationService;

    @PostMapping("/create")
    public ResponseEntity<MedicalRecord> createRecord(@RequestBody MedicalRecord record) {
        MedicalRecord savedRecord = medicalRecordService.createRecord(record);
        return ResponseEntity.ok(savedRecord);
    }

    @PostMapping("/create-from-consultation")
    public String createRecordFromConsultation(@RequestParam Long consultationId, @RequestParam String prescription, @RequestParam String report, Authentication authentication) {
        String email = authentication.getName();
        User doctor = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        Consultation consultation = consultationService.getConsultationById(consultationId);
        if (!consultation.getAppointment().getDoctor().equals(doctor)) {
            throw new RuntimeException("Unauthorized");
        }
        MedicalRecord record = new MedicalRecord();
        record.setPatient(consultation.getAppointment().getPatient());
        record.setDoctor(doctor);
        record.setPrescription(prescription);
        record.setReport(report);
        record.setDate(java.time.LocalDate.now());
        medicalRecordService.createRecord(record);
        return "redirect:/consultation/" + consultationId;
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<MedicalRecord>> getRecordsByPatient(@PathVariable Long patientId) {
        User patient = userService.findById(patientId);
        List<MedicalRecord> records = medicalRecordService.getRecordsByPatient(patient);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<MedicalRecord>> getRecordsByDoctor(@PathVariable Long doctorId) {
        User doctor = userService.findById(doctorId);
        List<MedicalRecord> records = medicalRecordService.getRecordsByDoctor(doctor);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/records")
    public String viewRecords(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        List<MedicalRecord> records;
        if (user.getRole() == User.Role.ADMIN) {
            records = medicalRecordService.getAllRecords();
        } else if (user.getRole() == User.Role.PATIENT) {
            records = medicalRecordService.getRecordsByPatient(user);
        } else {
            records = medicalRecordService.getRecordsByDoctor(user);
        }
        model.addAttribute("records", records);
        model.addAttribute("user", user);
        return "records";
    }
}
