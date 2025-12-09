package com.example.Online_Appointment_System.service.impl;

import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.repository.ConsultationRepository;
import com.example.Online_Appointment_System.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultationServiceImpl implements ConsultationService {
    @Autowired
    private ConsultationRepository consultationRepository;

    @Override
    public Consultation startConsultation(Consultation consultation) {
        if (consultation.getStartTime() == null) {
            consultation.setStartTime(LocalDateTime.now());
        }
        return consultationRepository.save(consultation);
    }

    @Override
    public Consultation getConsultationByAppointment(Appointment appointment) {
        return consultationRepository.findByAppointment(appointment);
    }

    @Override
    public Consultation updateConsultationStatus(Long id, Consultation.Status status) {
        Consultation consultation = consultationRepository.findById(id).orElseThrow(() -> new RuntimeException("Consultation not found"));
        consultation.setStatus(status);
        return consultationRepository.save(consultation);
    }

    @Override
    public List<Consultation> getConsultationsByUser(User user) {
        if (user.getRole() == User.Role.PATIENT) {
            return consultationRepository.findByAppointmentPatient(user);
        } else {
            return consultationRepository.findByAppointmentDoctor(user);
        }
    }

    @Override
    public Consultation getConsultationById(Long id) {
        return consultationRepository.findById(id).orElseThrow(() -> new RuntimeException("Consultation not found"));
    }

    @Override
    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }
}
