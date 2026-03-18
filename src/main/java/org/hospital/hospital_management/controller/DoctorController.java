package org.hospital.hospital_management.controller;

import org.hospital.hospital_management.dto.DoctorDTO;
import org.hospital.hospital_management.service.DoctorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DoctorController {
    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }
        @GetMapping("/doctor")
        public List<DoctorDTO> getDoctor(){
            return service.getAllDoctor();
        }

}
