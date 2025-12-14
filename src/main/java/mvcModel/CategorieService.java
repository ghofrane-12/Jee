package mvcModel;

import java.util.ArrayList;
import java.util.List;

import entities.Categorie;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class CategorieService
 */
@Stateless
@LocalBean
public class CategorieService {
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    /**
     * Default constructor. 
     */
    public CategorieService() {
        // TODO Auto-generated constructor stub
    }
    public List<Categorie> getAllCategories()
    {
    List<Categorie> categories = new ArrayList<Categorie>();
    TypedQuery<Categorie> query =
    em.createNamedQuery("Categorie.findAll",Categorie.class);
    categories = query.getResultList();
    return categories;
    }
    public int getCategorieIdByName(String nomCategorie) {
    	int idcat=0;
    	List<Categorie> categories;
    	try {
    	TypedQuery<Categorie> query =
         	   em.createNamedQuery("Categorie.findIdCategorie",Categorie.class);
        query.setParameter(1, nomCategorie);
        categories=query.getResultList();
        if(categories!= null && categories.size()!=0)
        	idcat = categories.get(0).getIdCategorie();
        return idcat;}
    	catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return 0;
		}
     }

}
