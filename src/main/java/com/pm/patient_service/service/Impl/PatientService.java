package com.pm.patient_service.service.Impl;

import com.pm.patient_service.Exceptions.EmailAlreadyExistException;
import com.pm.patient_service.Exceptions.PatientNotFoundException;
import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.mapper.PatientMapper;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.PatientRepository;
import com.pm.patient_service.service.Interface.IPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService implements IPatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public List<PatientResponseDTO> getpatients() {
        List<Patient> patients=patientRepository.findAll();

        List<PatientResponseDTO> patientResponseDTOs=patients.stream()
                .map(PatientMapper::toDTO).toList();

        return patientResponseDTOs;
    }

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        boolean existingPatient=patientRepository.existsByEmail(patientRequestDTO.getEmail());

        if (existingPatient){
            throw new EmailAlreadyExistException("this email is already registered: "+patientRequestDTO.getEmail());
        }
        Patient newPatient=patientRepository.save(PatientMapper.toModel(patientRequestDTO));

        return PatientMapper.toDTO(newPatient);
    }

    @Override
    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO) {
        Patient patient=patientRepository.findById(id).orElseThrow(
                () -> new PatientNotFoundException("Patient not found with ID: "+id));

        boolean existingPatient=patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id);

        if (existingPatient){
            throw new EmailAlreadyExistException("this email is already registered: "+patientRequestDTO.getEmail());
        }

        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));

        Patient updatedPatient=patientRepository.save(patient);

        return PatientMapper.toDTO(updatedPatient);
    }

    @Override
    public PatientResponseDTO getPatientById(UUID id) {
        Patient patient=patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: "+id));

        return PatientMapper.toDTO(patient);
    }

    @Override
    public void deletePatient(UUID id) {
        Patient patient=patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: "+id));

        patientRepository.deleteById(id);
    }
}
