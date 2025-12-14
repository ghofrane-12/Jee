package mvcModel;

import java.util.List;

import entities.Compte;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class CompteService
 */
@Stateless
@LocalBean
public class CompteService {

    /**
     * Default constructor. 
     */
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    public CompteService() {
        // TODO Auto-generated constructor stub
    }
    public Compte getCompte(String email ,String mdp ){
    	Compte compte = null;
    	List<Compte> comptes;
    	TypedQuery<Compte> query = em.createNamedQuery("Compte.findCompte", Compte.class);
    	query.setParameter(1, email);
    	query.setParameter(2, mdp);
    	comptes = query.getResultList();
    	if(comptes!= null && comptes.size()!=0)
    		compte = comptes.get(0);
    	return compte;

    }

}
