package main.java.controller;

import java.util.Vector;

import main.JavaFrame.web.annotations.controller.*;
import main.JavaFrame.java.modele.*;
import main.java.modele.*;
import main.java.service.*;
import main.java.config.*;

@Controller
public class UtilisateurController {
    private final UtilisateurService utilisateurService;
    private final Utilitaire utilitaire;

    public UtilisateurController(){
        this.utilisateurService=SpringContext.getBean(UtilisateurService.class);
        this.utilitaire=new Utilitaire();
    }

    @UrlMapping(url="/",method="get")
    public ModelAndView afficherLogin(MySession mySession){

        ModelAndView modelView = new ModelAndView();
        modelView.setView("login");

        utilitaire.getErreur(mySession,modelView);

        return modelView;
    }

    @UrlMapping(url="/login",method="post")
    public String afficherLogin(@ModelAttribute Utilisateur utilisateur,MySession mySession){
        try {

            if(utilisateur.getPseudo() == null || utilisateur.getPseudo().isEmpty()){
                throw new Exception("Le Pseudo est obligatoire.");
            }

            if(utilisateur.getPassword() == null){
                throw new Exception("Le mot de passe est obligatoire.");
            }

            utilisateurService.getUser(utilisateur);

            mySession.addAttribute("userId",utilisateur.getId());
            mySession.addAttribute("roleUser",utilisateur.getRole().getLibelle());

            return "redirect:/accueil";
        }catch (Exception e){
            mySession.addAttribute("erreur",e.getMessage());
            return "redirect:/";
        }
    }

    @Auth()
    @UrlMapping(url="/accueil",method="get")
    public ModelAndView afficherAccueil(MySession mySession){
        ModelAndView modelView = new ModelAndView();
        modelView.setView("accueil");

        try {
            Utilisateur utilisateur = utilisateurService.getById((int) mySession.getAttribute("userId"));

            modelView.addObject("utilisateur",utilisateur);
            modelView.addObject("roleUser",mySession.getAttribute("roleUser"));
        } catch (Exception e) {
            modelView.addObject("erreur",e.getMessage());
        }

        return modelView;
    }

    @Auth()
    @UrlMapping(url="/logout",method="get")
    public String deconnexion(MySession mySession){
        mySession.getAttributs().clear();

        return "redirect:/";
    }



    @Auth()
    @UrlMapping(url="/test1",method="get")
    public ModelAndView methode1(){
        ModelAndView modelView = new ModelAndView();
        modelView.setView("liste");

        Vector<String> liste = new Vector<>();
        liste.add("voiture");
        liste.add("camion");
        liste.add("bateau");

        modelView.addObject("liste",liste);
        
        return modelView;
    }

    @UrlMapping(url="/test11",method="get")
    @WebAPI
    public String methode11(){
        return "[{\"Test\" : \"Test d'api qui retourne string\"},{\"Test 2\" : \"Test 2 d'api qui retourne string\"}]";
    }



    @Auth()
    @UrlMapping(url="/formulaire",method="get")
    public ModelAndView formulaire(MySession mySession){
        ModelAndView modelView = new ModelAndView();
        modelView.setView("formulaire");

        String nom = (String) mySession.getAttribute("nom");
        String user = "Bienvenue "+nom;

        modelView.addObject("user",user);

        return modelView;
    }

    @Auth(roles={"admin","prof"})
    @UrlMapping(url="/afficher",method="post")
    public ModelAndView afficher(@ModelAttribute Note note, @ModelAttribute MapFile fichier, MySession mySession, int age,String nom,String prenom){
        ModelAndView modelView = new ModelAndView();
        modelView.setView("affichage");

        mySession.addAttribute("test 3", note);
        mySession.removeAttribute("test 1");

        String etudiant= nom+" "+prenom+" Age: "+age+". Note: matiere: "+note.getNom()+", moyenne: "+note.getMoyenne()+", Session Test 2: "+mySession.getAttribute("test 2");

        try {
            fichier.sauvegarderFichier(Config.get("dossier.fichier"));
        }catch (Exception e){
            modelView.addObject("erreur",e.getMessage());
        }

        modelView.addObject("etudiant",etudiant);
         
        return modelView;
    }
}
