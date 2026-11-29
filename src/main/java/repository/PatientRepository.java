package main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import main.java.modele.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer>{

}
