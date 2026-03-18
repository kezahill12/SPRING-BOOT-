package org.hospital.hospital_management.service;

import org.hospital.hospital_management.dto.DoctorDTO;
import org.hospital.hospital_management.model.Doctor;
import org.hospital.hospital_management.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {
    private final DoctorRepository Repository;


    public DoctorService(DoctorRepository repository) {
        Repository = repository;
    }

    public List<DoctorDTO> getAllDoctor(){
        return Repository.findAll()
                .stream()
                .map(user ->new DoctorDTO(user.getFirst_name(), user.getLast_name(), user.getSpeciality()))
                .collect(Collectors.toList());
    }
}



