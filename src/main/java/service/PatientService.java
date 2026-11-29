package main.java.service;

import main.java.repository.*;
import main.java.modele.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private final PatientRepository patientRepository;
    private final Utilitaire utilitaire;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
        this.utilitaire = new Utilitaire();
    }

    public List<Patient> getAllPatient() throws Exception{
        return patientRepository.findAll();
    }

    public void save(Patient patient) throws Exception{
        patientRepository.save(patient);
        patient.setMatricule(utilitaire.genererMatricule("PA",patient.getId()));

        patientRepository.save(patient);
    }

    public Patient getById(int id) throws Exception{
        Patient patient = patientRepository.findById(id).orElse(null);

        if (patient==null) throw new Exception("Le patient est introuvable");

        return patient;
    }

    public void update(Patient patient) throws Exception{
        Patient patientTrouver = getById(patient.getId());

        patientTrouver.setCin(patient.getCin());
        patientTrouver.setNom(patient.getNom());
        patientTrouver.setPrenom(patient.getPrenom());
        patientTrouver.setDateNaissance(patient.getDateNaissance());

        save(patientTrouver);
    }

    public void delete(int id) throws Exception{
        Patient patient = getById(id);

        patientRepository.delete(patient);
    }
}
