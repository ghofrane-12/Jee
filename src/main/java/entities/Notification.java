package entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the notification database table.
 * 
 */
@Entity
@NamedQuery(name="Notification.findAll", query="SELECT n FROM Notification n")
public class Notification implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int idNotification;

	@Lob
	private String message;

	private String statut;

	//bi-directional many-to-many association to Compte
	@ManyToMany(fetch=FetchType.EAGER)
	@JoinTable(
		name="compte_has_notification"
		, joinColumns={
			@JoinColumn(name="idNotification")
			}
		, inverseJoinColumns={
			@JoinColumn(name="idCompte")
			}
		)
	private List<Compte> comptes;

	public Notification() {
	}

	public int getIdNotification() {
		return this.idNotification;
	}

	public void setIdNotification(int idNotification) {
		this.idNotification = idNotification;
	}

	public String getMessage() {
		return this.message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getStatut() {
		return this.statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public List<Compte> getComptes() {
		return this.comptes;
	}

	public void setComptes(List<Compte> comptes) {
		this.comptes = comptes;
	}

}