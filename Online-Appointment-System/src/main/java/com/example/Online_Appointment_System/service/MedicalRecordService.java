package com.example.Online_Appointment_System.service;

import com.example.Online_Appointment_System.model.entity.MedicalRecord;
import com.example.Online_Appointment_System.model.entity.User;
import java.util.List;

public interface MedicalRecordService {
    MedicalRecord createRecord(MedicalRecord record);
    List<MedicalRecord> getRecordsByPatient(User patient);
    List<MedicalRecord> getRecordsByDoctor(User doctor);
    List<MedicalRecord> getAllRecords();
}
