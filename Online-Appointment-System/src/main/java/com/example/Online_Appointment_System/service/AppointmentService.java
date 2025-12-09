package com.example.Online_Appointment_System.service;

import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.model.entity.User;
import java.util.List;

public interface AppointmentService {
    Appointment bookAppointment(Appointment appointment);
    List<Appointment> getAppointmentsByPatient(User patient);
    List<Appointment> getAppointmentsByDoctor(User doctor);
    Appointment updateAppointmentStatus(Long id, Appointment.Status status);
    Appointment getAppointmentById(Long id);
    List<Appointment> getAllAppointments();
}
