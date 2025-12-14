package mvcModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import entities.Offre;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class OffreService
 */
@Stateless
@LocalBean
public class OffreService {
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    /**
     * Default constructor. 
     */
    public OffreService() {
        // TODO Auto-generated constructor stub
    }
    public List<Offre> getAllOffres()
    {
    List<Offre> offres = new ArrayList<Offre>();
    TypedQuery<Offre> query =
    em.createNamedQuery("Offre.findAll",Offre.class);
    offres = query.getResultList();
    return offres;
    }
    public List<Offre> getAllOffresByEnchere(int idEnchere){
   	 List<Offre> offres = new ArrayList<Offre>();
        TypedQuery<Offre> query =
        em.createNamedQuery("Offre.findByEnchere",Offre.class);
        query.setParameter(1, idEnchere);
       offres = query.getResultList();
       return offres;

   }
    public BigDecimal OffreMax(int idEnchere){
        List<Offre> offres =getAllOffresByEnchere(idEnchere);
    BigDecimal max = BigDecimal.ZERO;
    for (Offre o : offres) {
    	  if (o.getMontant().compareTo(max) > 0) {
    	        max = o.getMontant();
    	        
    	    }
    }
    return max;
    }
    
    public int getCompteMax(int idEnchere) {
        List<Offre> offres =getAllOffresByEnchere(idEnchere);
       BigDecimal max = BigDecimal.ZERO;
       int idc=0;
       for (Offre o : offres) {
       	  if (o.getMontant().compareTo(max) > 0) {
       	        max = o.getMontant();
       	        idc=o.getCompte().getIdCompte();
       	        
       	    }
       }
       return idc;
       } 




}
