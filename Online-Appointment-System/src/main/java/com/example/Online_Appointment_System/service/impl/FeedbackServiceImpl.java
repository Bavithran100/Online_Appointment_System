package com.example.Online_Appointment_System.service.impl;

import com.example.Online_Appointment_System.model.entity.Feedback;
import com.example.Online_Appointment_System.model.entity.Appointment;
import com.example.Online_Appointment_System.repository.FeedbackRepository;
import com.example.Online_Appointment_System.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;

    @Override
    public Feedback submitFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    @Override
    public List<Feedback> getFeedbackByAppointment(Appointment appointment) {
        return feedbackRepository.findByAppointment(appointment);
    }

    @Override
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }
}
