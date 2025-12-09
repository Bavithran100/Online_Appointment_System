package com.example.Online_Appointment_System.service;

import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import java.util.List;

public interface ConsultationService {
    Consultation startConsultation(Consultation consultation);
    Consultation getConsultationByAppointment(Appointment appointment);
    Consultation updateConsultationStatus(Long id, Consultation.Status status);
    List<Consultation> getConsultationsByUser(User user);
    Consultation getConsultationById(Long id);
    List<Consultation> getAllConsultations();
}
