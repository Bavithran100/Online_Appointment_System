package com.example.Online_Appointment_System.repository;

import com.example.Online_Appointment_System.model.entity.MedicalRecord;
import com.example.Online_Appointment_System.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByPatient(User patient);
    List<MedicalRecord> findByDoctor(User doctor);
}
