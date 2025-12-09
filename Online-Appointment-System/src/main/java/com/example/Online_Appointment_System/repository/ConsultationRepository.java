package com.example.Online_Appointment_System.repository;

import com.example.Online_Appointment_System.model.entity.Consultation;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    Consultation findByAppointment(Appointment appointment);
    List<Consultation> findByAppointmentPatient(User patient);
    List<Consultation> findByAppointmentDoctor(User doctor);
}
