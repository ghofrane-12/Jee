package entities;

import java.io.Serializable;

import jakarta.ejb.EJB;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the enchere database table.
 * 
 */
@Entity
@NamedQuery(name="Enchere.findAll", query="SELECT e FROM Enchere e")
public class Enchere implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int idEnchere;
	@Temporal(TemporalType.DATE)
	@Column(name="date_debut")
	private Date dateDebut;

	@Temporal(TemporalType.DATE)
	@Column(name="date_fin")
	private Date dateFin;

	@Column(name="prix_actuel")
	private BigDecimal prixActuel;

	//bi-directional many-to-one association to Compte
	@ManyToOne
	@JoinColumn(name="idCompte")
	private Compte compte;

	//bi-directional many-to-one association to Statut
	@ManyToOne
	@JoinColumn(name="idStatut")
	private Statut statut;

	//bi-directional many-to-one association to Offre
	@OneToMany(mappedBy="enchere", fetch=FetchType.EAGER)
	private List<Offre> offres;

	//bi-directional one-to-one association to Produit
	@OneToOne
	@JoinColumn(name = "idProduit") 
	private Produit produit;

	public Enchere() {
	}

	public int getIdEnchere() {
		return this.idEnchere;
	}

	public void setIdEnchere(int idEnchere) {
		this.idEnchere = idEnchere;
	}

	public Date getDateDebut() {
		return this.dateDebut;
	}

	public void setDateDebut(Date dateDebut) {
		this.dateDebut = dateDebut;
	}

	public Date getDateFin() {
		return this.dateFin;
	}

	public void setDateFin(Date dateFin) {
		this.dateFin = dateFin;
	}

	public BigDecimal getPrixActuel() {
		return this.prixActuel;
	}

	public void setPrixActuel(BigDecimal prixActuel) {
		this.prixActuel = prixActuel;
	}

	public Compte getCompte() {
		return this.compte;
	}

	public void setCompte(Compte compte) {
		this.compte = compte;
	}

	public Statut getStatut() {
		return this.statut;
	}

	public void setStatut(Statut statut) {
		this.statut = statut;
	}

	public List<Offre> getOffres() {
		return this.offres;
	}

	public void setOffres(List<Offre> offres) {
		this.offres = offres;
	}

	public Offre addOffre(Offre offre) {
		getOffres().add(offre);
		offre.setEnchere(this);

		return offre;
	}

	public Offre removeOffre(Offre offre) {
		getOffres().remove(offre);
		offre.setEnchere(null);

		return offre;
	}

	public Produit getProduit() {
		return produit;
	}

	public void setProduit(Produit produit) {
		this.produit = produit;
	}


}