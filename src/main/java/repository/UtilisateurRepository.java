package main.java.repository;

import main.java.modele.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer>{
    public Utilisateur findByPassword(String password);
    public Utilisateur findByPseudo(String pseudo);
}
