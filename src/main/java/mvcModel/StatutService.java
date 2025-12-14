package mvcModel;

import java.util.ArrayList;
import java.util.List;

import entities.Statut;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class StatutService
 */
@Stateless
@LocalBean
public class StatutService {
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    /**
     * Default constructor. 
     */
    public StatutService() {
        // TODO Auto-generated constructor stub
    }
    public List<Statut> getAllStatuts()
    {
    List<Statut> statuts = new ArrayList<Statut>();
    TypedQuery<Statut> query =
    em.createNamedQuery("Statut.findAll",Statut.class);
    statuts = query.getResultList();
    return statuts;
    }
    public int StatutIdByName(String type) {
    	int ids=0;
    	List<Statut> statuts;
    	try {
    	TypedQuery<Statut> query =
         	   em.createNamedQuery("Statut.findIdStatut",Statut.class);
        query.setParameter(1, type);
        statuts=query.getResultList();
        if(statuts!= null && statuts.size()!=0)
        	ids = statuts.get(0).getIdStatut();
        return ids;}
    	catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return 0;
		}
     }

}
