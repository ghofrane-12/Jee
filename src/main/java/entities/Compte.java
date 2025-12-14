package entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the compte database table.
 * 
 */
@Entity
@NamedQueries({
@NamedQuery(name="Compte.findAll", query="SELECT c FROM Compte c"),
@NamedQuery(name="Compte.findCompte", query="SELECT c FROM Compte c where c.email= ?1 and c.mdp = ?2")


})
public class Compte implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int idCompte;

	private String email;

	private String mdp;

	private String role;

	//bi-directional many-to-many association to Notification
	@ManyToMany(mappedBy="comptes", fetch=FetchType.EAGER)
	private List<Notification> notifications;

	//bi-directional many-to-one association to Enchere
	@OneToMany(mappedBy="compte", fetch=FetchType.EAGER)
	private List<Enchere> encheres;

	//bi-directional many-to-one association to Offre
	@OneToMany(mappedBy="compte", fetch=FetchType.EAGER)
	private List<Offre> offres;

	//bi-directional many-to-one association to Utilisateur
	@OneToMany(mappedBy="compte", fetch=FetchType.EAGER)
	private List<Utilisateur> utilisateurs;

	public Compte() {
	}

	public int getIdCompte() {
		return this.idCompte;
	}

	public void setIdCompte(int idCompte) {
		this.idCompte = idCompte;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMdp() {
		return this.mdp;
	}

	public void setMdp(String mdp) {
		this.mdp = mdp;
	}

	public String getRole() {
		return this.role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<Notification> getNotifications() {
		return this.notifications;
	}

	public void setNotifications(List<Notification> notifications) {
		this.notifications = notifications;
	}

	public List<Enchere> getEncheres() {
		return this.encheres;
	}

	public void setEncheres(List<Enchere> encheres) {
		this.encheres = encheres;
	}

	public Enchere addEnchere(Enchere enchere) {
		getEncheres().add(enchere);
		enchere.setCompte(this);

		return enchere;
	}

	public Enchere removeEnchere(Enchere enchere) {
		getEncheres().remove(enchere);
		enchere.setCompte(null);

		return enchere;
	}

	public List<Offre> getOffres() {
		return this.offres;
	}

	public void setOffres(List<Offre> offres) {
		this.offres = offres;
	}

	public Offre addOffre(Offre offre) {
		getOffres().add(offre);
		offre.setCompte(this);

		return offre;
	}

	public Offre removeOffre(Offre offre) {
		getOffres().remove(offre);
		offre.setCompte(null);

		return offre;
	}

	public List<Utilisateur> getUtilisateurs() {
		return this.utilisateurs;
	}

	public void setUtilisateurs(List<Utilisateur> utilisateurs) {
		this.utilisateurs = utilisateurs;
	}

	public Utilisateur addUtilisateur(Utilisateur utilisateur) {
		getUtilisateurs().add(utilisateur);
		utilisateur.setCompte(this);

		return utilisateur;
	}

	public Utilisateur removeUtilisateur(Utilisateur utilisateur) {
		getUtilisateurs().remove(utilisateur);
		utilisateur.setCompte(null);

		return utilisateur;
	}

}