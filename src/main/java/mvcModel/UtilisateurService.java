package mvcModel;

import java.util.ArrayList;
import java.util.List;

import entities.Utilisateur;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class UtilisateurService
 */
@Stateless
@LocalBean
public class UtilisateurService {

    /**
     * Default constructor. 
     */
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    public UtilisateurService() {
        // TODO Auto-generated constructor stub
    }
    public List<Utilisateur> getAllUtilisateurs()
    {
    List<Utilisateur> utilisateurs = new ArrayList<Utilisateur>();
    TypedQuery<Utilisateur> query =
    em.createNamedQuery("Utilisateur.findAll",Utilisateur.class);
    utilisateurs = query.getResultList();
    return utilisateurs;
    }

}
