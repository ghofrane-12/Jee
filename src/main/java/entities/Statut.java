package entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the statut database table.
 * 
 */
@Entity
@NamedQueries({
@NamedQuery(name="Statut.findAll", query="SELECT s FROM Statut s"),
@NamedQuery(name="Statut.findIdStatut", query="SELECT s FROM Statut s where s.type= ?1")
})
public class Statut implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int idStatut;

	private String type;

	//bi-directional many-to-one association to Enchere
	@OneToMany(mappedBy="statut", fetch=FetchType.EAGER)
	private List<Enchere> encheres;

	public Statut() {
	}

	public int getIdStatut() {
		return this.idStatut;
	}

	public void setIdStatut(int idStatut) {
		this.idStatut = idStatut;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<Enchere> getEncheres() {
		return this.encheres;
	}

	public void setEncheres(List<Enchere> encheres) {
		this.encheres = encheres;
	}

	public Enchere addEnchere(Enchere enchere) {
		getEncheres().add(enchere);
		enchere.setStatut(this);

		return enchere;
	}

	public Enchere removeEnchere(Enchere enchere) {
		getEncheres().remove(enchere);
		enchere.setStatut(null);

		return enchere;
	}

}