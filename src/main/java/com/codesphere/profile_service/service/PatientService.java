package com.codesphere.profile_service.service;

import com.codesphere.profile_service.dtos.PatientDTO;
import com.codesphere.profile_service.exception.CareSphereException;

public interface PatientService {

    public Long addPatient(PatientDTO patientDto) throws CareSphereException;
    public PatientDTO getPatientById(Long id) throws CareSphereException;
}
