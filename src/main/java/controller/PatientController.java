package main.java.controller;

import main.JavaFrame.web.annotations.controller.*;
import main.JavaFrame.java.modele.*;
import main.java.modele.*;
import main.java.service.*;
import main.java.config.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
            utilitaire.creerQrcode("qrcode_id", patient.getId());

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
    @UrlMapping(url = "/patient/fiche/{id}",method = "get")
    public ModelAndView afficherFiche(@PathVariable(nom = "id") int id){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setView("/patient/fiche");

        try {
            Patient patient = patientService.getById(id);

            String urlQrcode = Config.get("url.cdn")+"/patient/"+id+"/qrcode/"+id+"-qrcode.png";

            modelAndView.addObject("patient",patient);
            modelAndView.addObject("urlQrcode",urlQrcode);
        } catch (Exception e) {
            modelAndView.addObject("erreur",e.getMessage());
        }

        return modelAndView;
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

    @WebAPI
    @UrlMapping(url="/api/patients",method="get")
    public List<Map<String,Object>> getAll(){
        List<Map<String,Object>> resultats = new ArrayList<>();

        try {
            List<Patient> patients = patientService.getAllPatient();

            for (Patient patient : patients){
                Map<String, Object> mapPatient = new HashMap<>();
                mapPatient.put("id",patient.getId());
                mapPatient.put("matricule",patient.getMatricule());
                mapPatient.put("cin",patient.getCin());
                mapPatient.put("nom",patient.getNom());
                mapPatient.put("prenom", patient.getPrenom());
                mapPatient.put("dateNaissance", patient.getDateNaissance());


                resultats.add(mapPatient);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            String erreur = "Oups, un probleme est survenue pour l'api /patient";

            Map<String, Object> message = new HashMap<>();
            message.put("erreur",erreur);

            resultats.add(message);
        }

        return resultats;
    }

    @WebAPI
    @UrlMapping(url="/api/patients/{id}",method="get")
    public Map<String,Object> getPatient(@PathVariable(nom = "id") int id){
        Map<String,Object> resultat = new HashMap<>();

        try {
            Patient patient = patientService.getById(id);

            resultat.put("id",patient.getId());
            resultat.put("matricule",patient.getMatricule());
            resultat.put("cin",patient.getCin());
            resultat.put("nom",patient.getNom());
            resultat.put("prenom", patient.getPrenom());
            resultat.put("dateNaissance", patient.getDateNaissance());

        } catch (Exception e) {
            System.out.println(e.getMessage());
            String erreur = "Oups, un probleme est survenue pour l'api /patients/"+id;

            Map<String, Object> message = new HashMap<>();
            message.put("erreur",erreur);

            return message;
        }

        return resultat;
    }

}
