package entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;


/**
 * The persistent class for the offre database table.
 * 
 */
@Entity
@NamedQueries({
@NamedQuery(name="Offre.findAll", query="SELECT o FROM Offre o"),
@NamedQuery(name="Offre.findByEnchere", query="SELECT o FROM Offre o WHERE o.enchere.idEnchere = ?1"
)
})
public class Offre implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int idOffre;

	@Temporal(TemporalType.DATE)
	private Date date;

	private BigDecimal montant;

	//bi-directional many-to-one association to Compte
	@ManyToOne
	@JoinColumn(name="idCompte")
	private Compte compte;

	//bi-directional many-to-one association to Enchere
	@ManyToOne
	@JoinColumn(name="idEnchere")
	private Enchere enchere;

	public Offre() {
	}

	public int getIdOffre() {
		return this.idOffre;
	}

	public void setIdOffre(int idOffre) {
		this.idOffre = idOffre;
	}

	public Date getDate() {
		return this.date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public BigDecimal getMontant() {
		return this.montant;
	}

	public void setMontant(BigDecimal montant) {
		this.montant = montant;
	}

	public Compte getCompte() {
		return this.compte;
	}

	public void setCompte(Compte compte) {
		this.compte = compte;
	}

	public Enchere getEnchere() {
		return this.enchere;
	}

	public void setEnchere(Enchere enchere) {
		this.enchere = enchere;
	}

}