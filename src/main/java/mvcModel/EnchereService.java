package mvcModel;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import entities.Enchere;
import entities.Produit;
import entities.Statut;
import entities.Categorie;
import entities.Compte;
import jakarta.ejb.EJB;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 * Session Bean implementation class EnchereService
 */
@Stateless
@LocalBean
public class EnchereService {
	
	@EJB
	private  ProduitService produitService;
	@EJB
	private  EnchereService enchereService;
	@EJB
	private  OffreService offreService;
    /**
     * Default constructor. 
     */
	@PersistenceContext(unitName="projetjee")
	private EntityManager em;
    public EnchereService() {
        // TODO Auto-generated constructor stub
    }
    public List<Enchere> getAllEncheres() {
        List<Enchere> encheres = new ArrayList<Enchere>();
        TypedQuery<Enchere> query = em.createNamedQuery("Enchere.findAll", Enchere.class);
        encheres = query.getResultList();
        try {
            for (Enchere enchere : encheres) {
                BigDecimal prixActuel = offreService.OffreMax(enchere.getIdEnchere());
                int idc = offreService.getCompteMax(enchere.getIdEnchere());
                enchere.setPrixActuel(prixActuel);

                if (idc != 0) {
                    Compte compte = em.find(Compte.class, idc);
                    if (compte != null) {
                        enchere.setCompte(compte);
                    } else {
                        System.out.println("No Compte found for id: " + idc);
                    }
                } else {
                    System.out.println("Invalid idCompte: " + idc);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encheres;
    }

    public Enchere getEncheretById(int idEnchere) {
        Enchere enchere = new Enchere();
        enchere= em.find(Enchere.class,idEnchere);
        return enchere;

    }
    public boolean modifier(int ide,int idpr, String nom,String description, int categorieid , String dateStart, String dateEnd, String prix_depart, String image)
    {
    	try {
			Enchere e=enchereService.getEncheretById(ide);
			LocalDate today = LocalDate.now();
			
			LocalDate dateStar = LocalDate.parse(dateStart);
			LocalDate dateEn = LocalDate.parse(dateEnd);


			int statutId;
			if (today.isBefore(dateStar)) {
			statutId = 1; 
			} else if ((today.isEqual(dateStar) || today.isAfter(dateStar)) && today.isBefore(dateEn)) {
			statutId = 2; 
			} else {
			statutId = 3; 
			}
			java.sql.Date Dated = java.sql.Date.valueOf(dateStart);
			java.sql.Date Datef = java.sql.Date.valueOf(dateEnd);
			e.setDateDebut(Dated);
			e.setDateFin(Datef);
			e.setStatut (em.find(Statut.class, statutId));
			em.merge(e);
			Produit p = produitService.getProduitById(idpr);
			if(p!=null) {
				p.setDescription(description);
				p.setNom(nom);
				p.setImage(image);
				BigDecimal prix = new BigDecimal(prix_depart);
				p.setPrixDepart(prix);
				Categorie c = em.find(Categorie.class, categorieid);
				p.setCategorie(c);		
				em.merge(p);
				return true;
			}
			else
				return false;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
    	
    }    
    public List<Enchere> getAllEncheresByCategorie(int idcat){
        List<Enchere> enchereS = new ArrayList<Enchere>();
        List<Enchere> encheres = enchereService.getAllEncheres();
        for(Enchere enchere:encheres) {
        	if(enchere.getProduit().getCategorie().getIdCategorie()==idcat) {
        		enchereS.add(enchere);
        	}
        }return enchereS;

    }
    public List<Enchere> getAllEncheresByStatut(int ids){
        List<Enchere> enchereS = new ArrayList<Enchere>();
        List<Enchere> encheres = enchereService.getAllEncheres();
        for(Enchere enchere:encheres) {
        	if(enchere.getStatut().getIdStatut()==ids) {
        		enchereS.add(enchere);
        	}
        }return enchereS;

    }


}
