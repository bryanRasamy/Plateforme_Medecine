package main.java.modele;

import javax.persistence.*;

@Entity
@Table(name = "utilisateur")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "id_role")
    private Role role;

    @Column(name = "pseudo", unique = true)
    private String pseudo;

    @Column(name = "password")
    private String password;

    /*Constructeur*/
    public Utilisateur(){

    }

    /*Setters*/
    public void setId(int id) {
        this.id = id;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /*Getters*/
    public int getId() {
        return id;
    }

    public Role getRole() {
        return role;
    }

    public String getPseudo() {
        return pseudo;
    }

    public String getPassword() {
        return password;
    }
}
