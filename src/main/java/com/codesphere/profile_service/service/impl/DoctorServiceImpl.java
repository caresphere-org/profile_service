package com.codesphere.profile_service.service.impl;

import com.codesphere.profile_service.dtos.DoctorDTO;
import com.codesphere.profile_service.exception.CareSphereException;
import com.codesphere.profile_service.repositories.DoctorRepository;
import com.codesphere.profile_service.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DoctorServiceImpl implements DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Long addDoctor(DoctorDTO doctorDTO) throws CareSphereException {
        if (doctorDTO.getEmail() != null && doctorRepository.findByEmail(doctorDTO.getEmail()).isPresent()) throw new CareSphereException("DOCTOR_ALREADY_EXISTS");
        if (doctorDTO.getLicenseNo() != null && doctorRepository.findByLicenseNo(doctorDTO.getLicenseNo()).isPresent()) throw new CareSphereException("DOCTOR_ALREADY_EXISTS");

        return doctorRepository.save(doctorDTO.toEntity()).getId();
    }

    @Override
    public DoctorDTO getDoctorById(Long id) throws CareSphereException{
        return doctorRepository.findById(id).orElseThrow(() -> new CareSphereException("DOCTOR_NOT_FOUND")).toDto();
    }
}
