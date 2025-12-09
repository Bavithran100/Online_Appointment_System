package com.example.Online_Appointment_System.service.impl;

import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.repository.AppointmentRepository;
import com.example.Online_Appointment_System.repository.ConsultationRepository;
import com.example.Online_Appointment_System.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Override
    public Appointment bookAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(User patient) {
        return appointmentRepository.findByPatient(patient);
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(User doctor) {
        return appointmentRepository.findByDoctor(doctor);
    }

    @Override
    @Transactional
    public Appointment updateAppointmentStatus(Long id, Appointment.Status status) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointment.setStatus(status);

        // If status is CONFIRMED, create a PENDING consultation if not exists
        if (status == Appointment.Status.CONFIRMED) {
            Consultation existingConsultation = consultationRepository.findByAppointment(appointment);
            if (existingConsultation == null) {
                Consultation consultation = new Consultation();
                consultation.setAppointment(appointment);
                consultation.setStatus(Consultation.Status.PENDING);
                consultation.setStartTime(LocalDateTime.now());
                consultation = consultationRepository.save(consultation);
            }
        }

        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
