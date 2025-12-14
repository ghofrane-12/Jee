package entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;


/**
 * The persistent class for the produit database table.
 * 
 */
@Entity
@NamedQueries({
	@NamedQuery(name="Produit.findAll", query="SELECT p FROM Produit p"),
@NamedQuery(name="Produit.findAllByCategorie", query="SELECT p FROM Produit p where p.categorie= ?1")
})
public class Produit implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int idProduit;

	@Lob
	private String description;

	private String image;

	private String nom;

	@Column(name="prix_depart")
	private BigDecimal prixDepart;

	//bi-directional many-to-one association to Categorie
	@ManyToOne
	@JoinColumn(name="idCategorie")
	private Categorie categorie;

	//bi-directional many-to-one association to Enchere
	@OneToOne(mappedBy = "produit")
	private Enchere enchere;


	public Produit() {
	}

	public int getIdProduit() {
		return this.idProduit;
	}

	public void setIdProduit(int idProduit) {
		this.idProduit = idProduit;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImage() {
		return this.image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getNom() {
		return this.nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public BigDecimal getPrixDepart() {
		return this.prixDepart;
	}

	public void setPrixDepart(BigDecimal prixDepart) {
		this.prixDepart = prixDepart;
	}

	public Categorie getCategorie() {
		return this.categorie;
	}

	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}

	public Enchere getEnchere() {
		return this.enchere;
	}

	public void setEnchere(Enchere enchere) {
		this.enchere = enchere;
	}

}