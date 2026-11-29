package main.java.modele;

import main.JavaFrame.java.modele.*;

public class Note {
    private String nom;
    private Double moyenne;
    // private MapFile fichier;

    /*Constructeur*/
    public Note(){

    }

    /*Setters*/
    public void setNom(String nom){
        this.nom=nom;
    }

    public void setMoyenne(Double moyenne){
        this.moyenne=moyenne;
    }

    // public void setFichier(MapFile Fichier){
    //     this.Fichier=Fichier;
    // }

    /*Getters*/
    public String getNom(){
        return this.nom;
    }

    public Double getMoyenne(){
        return this.moyenne;
    }

    // public MapFile getFichier(){
    //     return this.Fichier;
    // }
}
