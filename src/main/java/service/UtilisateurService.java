package main.java.service;

import main.java.modele.*;
import main.java.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurService {
    @Autowired
    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Utilisateur getById(int id) throws Exception{
        return utilisateurRepository.findById(id).orElse(null);
    }

    public Utilisateur getByPseudo(String pseudo) throws Exception{
        return utilisateurRepository.findByPseudo(pseudo);
    }

    public void getUser(Utilisateur utilisateur) throws Exception{
        Utilisateur userTrouver = getByPseudo(utilisateur.getPseudo());

        if (userTrouver==null) throw new Exception("Le pseudo est invalide");

        if (!userTrouver.getPassword().equals(utilisateur.getPassword())) throw new Exception("Le mot de passe est invalide");

        utilisateur.setId(userTrouver.getId());
        utilisateur.setPassword(userTrouver.getPassword());
        utilisateur.setPseudo(userTrouver.getPseudo());
        utilisateur.setRole(userTrouver.getRole());
    }

}
