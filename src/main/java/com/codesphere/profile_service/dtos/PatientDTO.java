package com.codesphere.profile_service.dtos;

import com.codesphere.profile_service.commons.enums.BloodGroup;
import com.codesphere.profile_service.entities.Patient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientDTO {

    private Long id;
    private String name;
    private String email;
    private LocalDateTime dob;
    private String phone;
    private String address;
    private String aadharNo;
    private BloodGroup bloodGroup;

    public Patient toEntity(){
        return new Patient(this.id, this.name, this.email, this.dob, this.phone, this.address, this.aadharNo, this.bloodGroup);
    }
}
