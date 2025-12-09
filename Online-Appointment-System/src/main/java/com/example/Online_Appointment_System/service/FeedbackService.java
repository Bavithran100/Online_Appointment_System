package com.example.Online_Appointment_System.service;

import com.example.Online_Appointment_System.model.entity.Feedback;
import com.example.Online_Appointment_System.model.entity.Appointment;
import java.util.List;

public interface FeedbackService {
    Feedback submitFeedback(Feedback feedback);
    List<Feedback> getFeedbackByAppointment(Appointment appointment);
    List<Feedback> getAllFeedback();
}
