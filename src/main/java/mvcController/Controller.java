package mvcController;

import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import mvcModel.CategorieService;
import mvcModel.CompteService;
import mvcModel.EnchereService;
import mvcModel.OffreService;
import mvcModel.ProduitService;
import mvcModel.StatutService;
import mvcModel.UtilisateurService;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import entities.Categorie;
import entities.Compte;
import entities.Enchere;
import entities.Offre;
import entities.Produit;
import entities.Statut;
import entities.Utilisateur;
/**
 * Servlet implementation class Controller
 */
@MultipartConfig
@WebServlet("/Controller")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
	@EJB
    private ProduitService produitService;
	@EJB
    private CompteService compteService;
	@EJB
    private UtilisateurService utilisateurService;
	@EJB
    private CategorieService categorieService;
	@EJB
    private StatutService statutService;
	@EJB
    private EnchereService enchereService;
	@EJB
	private  OffreService offreService;
	@Resource(lookup = "java:/MysqlXADATAS")
    private DataSource dataSource;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        String btn = request.getParameter("MyBtn");

        if (btn != null && btn.equals("connect")) {
            String email = request.getParameter("email");
            String pwd = request.getParameter("password");
            Compte compte = compteService.getCompte(email, pwd);
            if(compte==null) {
        	    request.setAttribute("msg", "Vérifiez votre compte !");
        	    request.getRequestDispatcher("authen.jsp").forward(request, response);
        	    return;
        	}
       
                int id=compte.getIdCompte();
            	List<Utilisateur> utilisateurs = utilisateurService.getAllUtilisateurs();
                for (Utilisateur u : utilisateurs) {
                	if(id==u.getCompte().getIdCompte()) {
                		
                    /*response.getWriter().append(u.getNom()).append("\n");
                    response.getWriter().append(u.getPrénom()).append("\n");*/
	                HttpSession session = request.getSession(true);
	                session.setMaxInactiveInterval(400);
	                session.setAttribute("us", u);
	                System.out.println(" trouvé = " + u.getNom()+" "+u.getPrenom() );
	                List<Enchere> encheres = enchereService.getAllEncheres();
	                request.setAttribute("Encherelist", encheres);
	                List<Categorie> categories = categorieService.getAllCategories();
	                request.setAttribute("cat", categories);
	                List<Statut> statuts=statutService.getAllStatuts();
	                request.setAttribute("Statutlist", statuts);
	                

	                if(u.getIdUtilisateur()==1) {
	                	request.getRequestDispatcher("gestion.jsp").forward(request, response);
    	
	                }
	                else {
	                	request.getRequestDispatcher("acheteur.jsp").forward(request, response);
	                }
	                /*else {
	    	            request.getRequestDispatcher("gestion.jsp").forward(request, response);
	                }*/
    	            return;
                	}}
                
            }else if(btn != null && btn.equals("modif")) {
                String idE = request.getParameter("id");
                int id = Integer.parseInt(idE);
                System.out.println(" trouvé = " + id );
                Enchere enchere =enchereService.getEncheretById(id);
                request.setAttribute("bid", enchere);
                //HttpSession session = request.getSession();
                //session.setAttribute("en", enchere);


                System.out.println("Enchère récupérée : " + enchere);

                List<Categorie> categories = categorieService.getAllCategories();
                request.setAttribute("cat", categories);
                request.getRequestDispatcher("ModifEnchere.jsp").forward(request, response);    
                }
            else if (btn != null && btn.equals("supp")) {
                String idE = request.getParameter("id");
                int id = Integer.parseInt(idE);
                
                Enchere enchere = enchereService.getEncheretById(id);
                
                if (enchere != null && enchere.getProduit() != null) {
                    int idp = enchere.getProduit().getIdProduit();
                    try (Connection connection = dataSource.getConnection()) {
                        String req = "DELETE from enchere WHERE idEnchere = ?";
                        PreparedStatement St = connection.prepareStatement(req);
                        St.setInt(1, id);
                        St.executeUpdate();
                        
                        String req1 = "DELETE from produit WHERE idProduit = ?";
                        PreparedStatement Sta = connection.prepareStatement(req1);
                        Sta.setInt(1, idp);
                        Sta.executeUpdate();
                        
                        request.setAttribute("msg", "Supprimé !");
                        request.getRequestDispatcher("gestion.jsp").forward(request, response);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        response.getWriter().println("Erreur SQL : " + e.getMessage());
                    }
                } else {
                    request.setAttribute("msg", "Enchère ou produit non trouvé.");
                    request.getRequestDispatcher("gestion.jsp").forward(request, response);
                }
            }
            else if (btn != null && btn.equals("filtreCategorie")) {
                String nomCategorie = request.getParameter("categorie");
                int idcat=categorieService.getCategorieIdByName(nomCategorie);
                System.out.println("Catégorie sélectionnée : " + nomCategorie);
                List<Enchere> encheres = enchereService.getAllEncheresByCategorie(idcat);
            	request.setAttribute("Encherelist", encheres);
            	request.getRequestDispatcher("gestion.jsp").forward(request, response);

            }   else if (btn != null && btn.equals("filtreStaut")) {
                String type = request.getParameter("statut");
                int ids=statutService.StatutIdByName(type);
                System.out.println("type sélectionnée : " + type);
                List<Enchere> encheres = enchereService.getAllEncheresByCategorie(ids);
            	request.setAttribute("Encherelist", encheres);
            	request.getRequestDispatcher("gestion.jsp").forward(request, response);

            }
            else if (btn != null && btn.equals("filtreCategories")) {
                String nomCategorie = request.getParameter("categorie");
                int idcat=categorieService.getCategorieIdByName(nomCategorie);
                System.out.println("Catégorie sélectionnée : " + nomCategorie);
                List<Enchere> encheres = enchereService.getAllEncheresByCategorie(idcat);
            	request.setAttribute("Encherelist", encheres);
            	request.getRequestDispatcher("acheteur.jsp").forward(request, response);

            }   else if (btn != null && btn.equals("filtreStauts")) {
                String type = request.getParameter("statut");
                int ids=statutService.StatutIdByName(type);
                System.out.println("type sélectionnée : " + type);
                List<Enchere> encheres = enchereService.getAllEncheresByCategorie(ids);
            	request.setAttribute("Encherelist", encheres);
            	request.getRequestDispatcher("acheteur.jsp").forward(request, response);

            }
            else if(btn != null && btn.equals("bid")) {
            	String iden = request.getParameter("iden");
            	String idcompte = request.getParameter("idcompte");

            	System.out.println("iden: " + iden + ", idcompte: " + idcompte);

            	if (iden != null && idcompte != null) {
            	    int idEn = Integer.parseInt(iden);
            	    int idC = Integer.parseInt(idcompte);
            	    request.setAttribute("idC", idC);
            	    request.setAttribute("idEn", idEn);
            	    request.getRequestDispatcher("offre.jsp").forward(request, response);
            	} else {
            	    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Paramètres manquants.");
            	}
	
            }          
            else if(btn != null && btn.equals("voir")) {
                String id = request.getParameter("id");
        	    int iden = Integer.parseInt(id);
        	    List<Offre> offres=offreService.getAllOffresByEnchere(iden);
        	    Enchere enchere=enchereService.getEncheretById(iden);
        	    request.setAttribute("en", enchere);
        	    request.setAttribute("off", offres);
        	    request.getRequestDispatcher("Consulter.jsp").forward(request, response);

            }

        
        

          
           
        
      
 }
     

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 String btn = request.getParameter("myBtn");
		 
		 System.out.println("Valeur de myBtn : " + btn);

	        if (btn != null && btn.equals("Creer")) {
	            String p1 = request.getParameter("email");
	            String p2 = request.getParameter("password");

	            try (Connection conn = dataSource.getConnection()) {
	                String query = "SELECT idCompte FROM Compte WHERE email = ? AND mdp = ?";
	                PreparedStatement CompteStmt = conn.prepareStatement(query);
	                CompteStmt.setString(1, p1);
	                CompteStmt.setString(2, p2);
	                ResultSet rs = CompteStmt.executeQuery();

	                if (!rs.next()) {
	                    String insertSql = "INSERT INTO compte (email, mdp, role) VALUES ( ?, ?, ?)";
	                    PreparedStatement insertStmt = conn.prepareStatement(insertSql,PreparedStatement.RETURN_GENERATED_KEYS);
	                    insertStmt.setString(1,p1);
	                    insertStmt.setString(2,p2);
	                    insertStmt.setString(3,"Acheteur");
	                    insertStmt.executeUpdate();
	                    ResultSet generatedKeys = insertStmt.getGeneratedKeys();
	                    int idCompte = 0;
	                    if (generatedKeys.next()) {
	                        idCompte = generatedKeys.getInt(1);
	                    }
	                    response.getWriter().println("compte ajoutée avec succès !");
	                    String insertuser = "INSERT INTO utilisateur (nom, prénom, ville, pays, code_postal, telephone, idCompte) VALUE (?, ?, ?, ?,?,?,?)";
	                    PreparedStatement insertStm = conn.prepareStatement(insertuser);
	                    String p5 = request.getParameter("nom");
	                    String p6 = request.getParameter("prenom"); 
	                    String p7 = request.getParameter("ville");
	                    String p8 = request.getParameter("pays");
	                    String p9 = request.getParameter("codep");
	                    String p10 = request.getParameter("num"); 
	                    insertStm.setString(1,p5);
	                    insertStm.setString(2,p6);
	                    insertStm.setString(3,p7);
	                    insertStm.setString(4,p8);
	                    insertStm.setString(5,p9);
	                    insertStm.setString(6,p10);
	                    insertStm.setInt(7, idCompte);
	                    insertStm.executeUpdate();
	                   
	                } else {
	                    request.setAttribute("msg","mail existe!");
			            request.getRequestDispatcher("formulaire.jsp").forward(request, response);
	                }
	            } catch (SQLException e) {
					// TODO Auto-generated catch block
	                e.printStackTrace();
	                response.getWriter().println("Erreur SQL : " + e.getMessage());
	            }
	        }
	        else if ("ajouter".equals(btn)) {
	            List<Categorie> categories = categorieService.getAllCategories();
	            request.setAttribute("cat", categories);
	            request.getRequestDispatcher("produit.jsp").forward(request, response);

	        } else if ("ajout".equals(btn)) {
	    	  String p = request.getParameter("nom");

	            try (Connection connect = dataSource.getConnection()) {
	                String prod = "SELECT idProduit FROM Produit WHERE nom = ?";
	                PreparedStatement name = connect.prepareStatement(prod);
	                name.setString(1,p);
	                ResultSet rs = name.executeQuery();
	                if (rs.next()) {
	                	 request.setAttribute("msg", "Probleme produit");
	  	                    request.getRequestDispatcher("produit.jsp").forward(request, response);
	                }
	                else{
	                    String article = "INSERT INTO produit (nom, prix_depart, idCategorie,image,description , idCompte) VALUES ( ?, ?, ?,?,?,?)";
	                    PreparedStatement articles = connect.prepareStatement(article, PreparedStatement.RETURN_GENERATED_KEYS);
	                    String p6 = request.getParameter("prix_depart");
	                    /*HttpSession session = request.getSession();
	                    int idCompte = (Integer) session.getAttribute("idCompte");*/
	                    String p7 = request.getParameter("categorie");
	                    String p9 = request.getParameter("description");
	                    int idcat=categorieService.getCategorieIdByName(p7);
	                    Part p8 = request.getPart("image");
	                    String fileName = Paths.get(p8.getSubmittedFileName()).getFileName().toString();
	                    articles.setString(1,p);
	                    articles.setString(2,p6);
	                    articles.setInt(3,idcat);
	                    System.out.println("idcat trouvé = " + idcat + " pour categorie = " + p7);
	                    articles.setString(4,fileName);
	                    articles.setString(5,p9);
	                    articles.setInt(6,1);
	                    articles.executeUpdate();
	                    ResultSet generatedKeys = articles.getGeneratedKeys();
	                    int idProduit = 0;
	                    if (generatedKeys.next()) {
	                    	idProduit = generatedKeys.getInt(1);
	                    	 /*HttpSession session = request.getSession();
	                    	 session.setAttribute("idpr",idProduit);*/
	             	        	String p10 = request.getParameter("dateStart");
	                             String p11 = request.getParameter("dateEnd");
	                             System.out.println("date" + p10 + " = " + p11);
	                         if(p10!=null && p11!=null) {
	                         	LocalDate dateStart = LocalDate.parse(p10);
	                             LocalDate dateEnd = LocalDate.parse(p11);
	                             LocalDate today = LocalDate.now();
	                             String statut=null;
	                             if(today.isBefore(dateStart)) {
	                             	statut="En attente";
	                             }
	                             else if(today.isEqual(dateStart) ||  today.isAfter(dateStart) && today.isBefore(dateEnd)) {
	                             	statut="En cours";
	                             }
	                             else {
	                                 request.setAttribute("msg", "verifier les dates");
	                                 request.getRequestDispatcher("produit.jsp").forward(request, response);
	                                 }	
	             	            List<Statut> statuts = statutService.getAllStatuts();
	             	            int idS=0;
	             	            for (Statut s : statuts) {
	             	                if (s.getType().equalsIgnoreCase(statut)) { 
	             	                    idS = s.getIdStatut();
	             	                    break;
	             	                }
	             	            }

	             	            if (idS == 0) {
	             	                request.setAttribute("msg", "Erreur : le statut \"" + statut + "\" est introuvable dans la base !");
	             	                request.getRequestDispatcher("produit.jsp").forward(request, response);
	             	                return;
	             	            }
	             	            try (Connection conn = dataSource.getConnection()) {
	                             String enchere = "INSERT INTO enchere (date_debut, date_fin, prix_actuel, idStatut,idCompte , idProduit) VALUES ( ?, ?, ?,?,?,?)";
	                             PreparedStatement encheres  = conn.prepareStatement(enchere);
	                             encheres.setString(1,p10);
	                             encheres.setString(2,p11);
	                             encheres.setInt(3,0);
	                             encheres.setInt(4,idS);
	                             encheres.setInt(5,1);
	                             encheres.setInt(6,idProduit);
	                             encheres.executeUpdate();
	                             request.setAttribute("msg", "enchere ajouté avec succès !");
		                         request.getRequestDispatcher("produit.jsp").forward(request, response);
	                         }
	             	            catch (SQLException e) {
	             					// TODO Auto-generated catch block
	             					e.printStackTrace();
	             				}
	                         
	                         }else {
	                         	request.setAttribute("msg", "Probleme enchere");
	                             request.getRequestDispatcher("produit.jsp").forward(request, response);	
	                         }
	             	        
	             	        }
	                    else {
	                    	  request.setAttribute("msg", "Probleme");
	  	                    request.getRequestDispatcher("produit.jsp").forward(request, response);
	                    }
	                    }
	                } catch (SQLException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
	             
	    
	             
	        } 
                else if (btn.equals("modifier")) {
                	String idenchere = request.getParameter("enchereId");

                	if (idenchere != null) {
                	    int idE = Integer.parseInt(idenchere);
                	    Enchere enchere = enchereService.getEncheretById(idE);
                	    System.out.println("Enchère récupérée dans doPost : " + enchere);
                	

	            int id=enchere.getProduit().getIdProduit();
		    	  String p1 = request.getParameter("nom");
		    	  String p2 = request.getParameter("categorieId");                   
		    	  String p3 = request.getParameter("description");
                  int p4= Integer.parseInt(p2);
  	            System.out.println("Enchère cat : " + p4);
	        	String p5 = request.getParameter("dateStart");
                String p6= request.getParameter("dateEnd");
                String p7 = request.getParameter("prix_depart");
                Part p8 = request.getPart("image");
                String fileName = Paths.get(p8.getSubmittedFileName()).getFileName().toString();
	            System.out.println("  : " + fileName);
                	
                boolean test =enchereService.modifier(idE, id, p1, p3, p4, p5, p6, p7, fileName);
                if(test) {
                    request.setAttribute("msg", "enchere modifié avec succès !");
                    request.getRequestDispatcher("ModifEnchere.jsp").forward(request, response);}	

                else {
                    request.setAttribute("msg", "probleme modification !");

                request.getRequestDispatcher("ModifEnchere.jsp").forward(request, response);}	

	        }}

                else if (btn.equals("encherir")) {
                	String iden = request.getParameter("ide");
        	     	String idcompte = request.getParameter("idc");
                	String montant = request.getParameter("montant");
             	  int idEn = Integer.parseInt(iden);
           	    int idC = Integer.parseInt(idcompte);
           	 BigDecimal m = BigDecimal.valueOf(Integer.parseInt(montant));
           	 System.out.println("Insertion offre : montant = " + m + ", idCompte = " + idC + ", idEnchere = " + idEn);
             Enchere enchere=enchereService.getEncheretById(idEn);
             if(enchere.getPrixActuel().compareTo(m)>0) {
             	 request.setAttribute("msg", "verifier votre offre");
                 request.getRequestDispatcher("offre.jsp").forward(request, response);
             	return;
             }
            	    LocalDate currentDate = LocalDate.now();
            	    try (Connection conn = dataSource.getConnection()) {
                        String offre = "INSERT INTO offre (montant, date ,idCompte ,idEnchere) VALUES ( ?, ?, ?,?)";
                        PreparedStatement offres  = conn.prepareStatement(offre);
                        offres.setBigDecimal(1, m);
                        offres.setDate(2,java.sql.Date.valueOf(currentDate));
                        offres.setInt(3,idC);
                        offres.setInt(4,idEn);
                        offres.executeUpdate();
                        request.setAttribute("msg", "offre ajouté !");
                        request.getRequestDispatcher("offre.jsp").forward(request, response);
            	    }catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            	    }
           
	}
}
