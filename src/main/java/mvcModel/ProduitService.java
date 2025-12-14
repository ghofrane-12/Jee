package mvcModel;

import java.util.ArrayList;
import java.util.List;

import entities.Produit;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class ProduitService
 */
@Stateless
@LocalBean
public class ProduitService {

    /**
     * Default constructor. 
     */
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    public ProduitService() {
        // TODO Auto-generated constructor stub
    }
    public List<Produit> getAllProduitsByCategorie(String categorie){
    List<Produit> produits = new ArrayList<Produit>();
    TypedQuery<Produit> query =
    em.createNamedQuery("Produit.findAllByCategorie",Produit.class);
    query.setParameter(1,categorie);
    produits = query.getResultList();
    return produits;
    }
    public Produit getProduitById(int idProduit) {
        Produit produit = new Produit();
        produit= em.find(Produit.class,idProduit);
        return produit;

    }
    

    

}
