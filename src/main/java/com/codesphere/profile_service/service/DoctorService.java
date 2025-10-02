package com.codesphere.profile_service.service;

import com.codesphere.profile_service.dtos.DoctorDTO;
import com.codesphere.profile_service.exception.CareSphereException;

public interface DoctorService {

    public Long addDoctor(DoctorDTO doctorDTO) throws CareSphereException;
    public DoctorDTO getDoctorById(Long id) throws CareSphereException;
}
