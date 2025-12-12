package com.pm.patient_service.service.Interface;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;

import java.util.List;
import java.util.UUID;

public interface IPatientService {

    List<PatientResponseDTO> getpatients();

    PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO);

    PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO);

    PatientResponseDTO getPatientById(UUID id);

    void deletePatient(UUID id);
}
