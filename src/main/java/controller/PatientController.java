package main.java.controller;

import main.JavaFrame.web.annotations.controller.*;
import main.JavaFrame.java.modele.*;
import main.java.modele.*;
import main.java.service.*;
import main.java.config.*;

import java.util.List;

@Controller
public class PatientController {
    private final PatientService patientService;
    private final Utilitaire utilitaire;

    public PatientController(){
        this.patientService=SpringContext.getBean(PatientService.class);
        this.utilitaire=new Utilitaire();
    }

    @Auth(roles = {"medecin"})
    @UrlMapping(url="/patient/liste",method="get")
    public ModelAndView afficherListe(){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setView("/patient/listePatient");

        try {
            List<Patient> patients = patientService.getAllPatient();

            modelAndView.addObject("listePatients",patients);
        } catch (Exception e) {
            modelAndView.addObject("erreur",e.getMessage());
        }

        return modelAndView;
    }


    @Auth(roles = {"medecin"})
    @UrlMapping(url = "/patient/form",method = "get")
    public ModelAndView afficherFormulaireAjout(MySession mySession){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setView("/patient/form");

        utilitaire.getErreur(mySession, modelAndView);

        return modelAndView;
    }

    @UrlMapping(url="/patient",method="post")
    public String sauvegarder(@ModelAttribute Patient patient, MySession mySession){
        try {
            /*Verification des champs s'ils sont vides*/
            if (patient==null){
                throw new Exception("Il faut remplir ce champ");
            }

            if(patient.getCin() == null || patient.getCin().isEmpty()){
                throw new Exception("Le CIN est obligatoire.");
            }

            if(patient.getNom() == null || patient.getNom().isEmpty()){
                throw new Exception("Le nom est obligatoire.");
            }

            if(patient.getPrenom() == null || patient.getPrenom().isEmpty()){
                throw new Exception("Le prenom est obligatoire.");
            }

            if(patient.getDateNaissance() == null ){
                throw new Exception("LLa date de naissance est obligatoire.");
            }

            patientService.save(patient);

            return "redirect:/patient/liste";

        } catch (Exception e) {
            mySession.addAttribute("erreur",e.getMessage());

            return "redirect:/patient/form";
        }
    }

    @Auth(roles = {"medecin"})
    @UrlMapping(url = "/patient/modifier",method = "get")
    public ModelAndView afficherFormulaireModif(int id, MySession mySession){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setView("/patient/modifier");

        utilitaire.getErreur(mySession, modelAndView);

        try {
            Patient patient = patientService.getById(id);

            modelAndView.addObject("patient",patient);
        } catch (Exception e) {
            modelAndView.addObject("erreur",e.getMessage());
        }

        return modelAndView;
    }

    @Auth(roles = {"medecin"})
    @UrlMapping(url="/patient/modifier",method="post")
    public String modifier(@ModelAttribute Patient patient, MySession mySession){
        try {
            /*Verification des champs s'ils sont vides*/
            if (patient==null){
                throw new Exception("Il faut remplir ce champ");
            }

            if(patient.getCin() == null || patient.getCin().isEmpty()){
                throw new Exception("Le CIN est obligatoire.");
            }

            if(patient.getNom() == null || patient.getNom().isEmpty()){
                throw new Exception("Le nom est obligatoire.");
            }

            if(patient.getPrenom() == null || patient.getPrenom().isEmpty()){
                throw new Exception("Le prenom est obligatoire.");
            }

            if(patient.getDateNaissance() == null ){
                throw new Exception("La date de naissance est obligatoire.");
            }

            patientService.update(patient);

            return "redirect:/patient/liste";

        } catch (Exception e) {
            mySession.addAttribute("erreur",e.getMessage());

            return "redirect:/patient/modifier?id="+patient.getId();
        }
    }

    @Auth(roles = {"medecin"})
    @UrlMapping(url="/patient/supprimer",method="post")
    public String supprimer(int id){
        try {
            patientService.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/patient/liste";
    }
}
