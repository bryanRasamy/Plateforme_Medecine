package main.java.controller;

import main.JavaFrame.java.modele.*;
import main.JavaFrame.web.annotations.controller.*;

import main.java.modele.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class TestController2 {
    @UrlMapping(url="/test2",method="get")
    @WebAPI
    public List<String> methode2(){
        List<String> resultat = new ArrayList<>();
        resultat.add("{\"Test\" : \"Test d'api qui retourne une liste\"}");
        resultat.add("{\"Test 2\" : \"Test d'api qui retourne une liste\"}");
        resultat.add("{\"Test 3\" : \"Test d'api qui retourne une liste\"}");

        return resultat;
    }

    @UrlMapping(url="/testSession",method="get")
    public ModelAndView methode22(MySession mySession){
        ModelAndView modelView = new ModelAndView();
        modelView.setView("affichage");

        Note note = (Note) mySession.getAttribute("test 3");

        String etudiant="Note: matiere: "+note.getNom()+", moyenne: "+note.getMoyenne()+", Session Test 1: "+mySession.getAttribute("test 1");

        modelView.addObject("etudiant",etudiant);

        return modelView;
    }
}
