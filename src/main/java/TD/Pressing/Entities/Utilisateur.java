package TD.Pressing.Entities;

import java.time.LocalDate;

import TD.Pressing.enumeration.Role;
import jakarta.persistence.*;


@Entity
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nomUtilisateur", nullable = false)
    private String nomUtilisateur;
    @Column(name = "password", nullable = false)
    private String password;
    private LocalDate dateCreation;
    @Column(name="role", nullable = false)
    private Role role;

    public Utilisateur() {
    }

    public Utilisateur(String nomUtilisateur, String password, LocalDate dateCreation, Role role) {
        this.nomUtilisateur = nomUtilisateur;
        this.password = password;
        this.dateCreation = dateCreation;
        this.role = role;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
