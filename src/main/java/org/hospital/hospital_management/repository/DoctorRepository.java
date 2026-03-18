package org.hospital.hospital_management.repository;

import org.hospital.hospital_management.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

    @Repository

    public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}




