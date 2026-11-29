package main.java.service;

import main.JavaFrame.java.modele.*;

public class Utilitaire {
    public void getErreur(MySession mySession, ModelAndView modelAndView){
        Object erreur = mySession.getAttribute("erreur");

        mySession.removeAttribute("erreur");
        modelAndView.addObject("erreur",erreur);
    }

    public String genererMatricule(String prefixe, int id){
        return String.format(prefixe+"%03d",id);
    }
}
