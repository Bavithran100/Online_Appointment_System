package com.example.Online_Appointment_System.service.impl;

import com.example.Online_Appointment_System.model.entity.MedicalRecord;
import com.example.Online_Appointment_System.model.entity.User;
import com.example.Online_Appointment_System.repository.MedicalRecordRepository;
import com.example.Online_Appointment_System.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalRecord createRecord(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }

    @Override
    public List<MedicalRecord> getRecordsByPatient(User patient) {
        return medicalRecordRepository.findByPatient(patient);
    }

    @Override
    public List<MedicalRecord> getRecordsByDoctor(User doctor) {
        return medicalRecordRepository.findByDoctor(doctor);
    }

    @Override
    public List<MedicalRecord> getAllRecords() {
        return medicalRecordRepository.findAll();
    }
}
