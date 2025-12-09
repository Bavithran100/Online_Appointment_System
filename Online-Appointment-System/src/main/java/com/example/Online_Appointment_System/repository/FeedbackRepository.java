package com.example.Online_Appointment_System.repository;

import com.example.Online_Appointment_System.model.entity.Feedback;
import com.example.Online_Appointment_System.model.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByAppointment(Appointment appointment);
    List<Feedback> findAll();
}
