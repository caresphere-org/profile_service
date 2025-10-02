package com.codesphere.profile_service.service.impl;

import com.codesphere.profile_service.dtos.PatientDTO;
import com.codesphere.profile_service.exception.CareSphereException;
import com.codesphere.profile_service.repositories.PatientRepository;
import com.codesphere.profile_service.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Long addPatient(PatientDTO patientDto) throws CareSphereException {
        if (patientDto.getEmail() != null && patientRepository.findByEmail(patientDto.getEmail()).isPresent()) throw new CareSphereException("PATIENT_ALREADY_EXISTS");
        if (patientDto.getAadharNo() != null && patientRepository.findByAadharNo(patientDto.getAadharNo()).isPresent()) throw new CareSphereException("PATIENT_ALREADY_EXISTS");

        return patientRepository.save(patientDto.toEntity()).getId();
    }

    @Override
    public PatientDTO getPatientById(Long id) throws CareSphereException {
        return patientRepository
                .findById(id)
                .orElseThrow(() -> new CareSphereException("PATIENT_NOT_FOUND"))
                .toDto();
    }
}
