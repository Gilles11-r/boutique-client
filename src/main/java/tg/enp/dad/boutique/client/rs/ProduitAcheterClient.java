/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.rs;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import tg.enp.dad.boutique.ProduitAchete;

/**
 *
 * @author USER
 */
public class ProduitAcheterClient {
    private final static String URL = "http://localhost:8080/boutique-ws/rs";
    private static ProduitAcheterClient instance;
    private final Client client;
    
    private ProduitAcheterClient() {
        this.client = ClientBuilder.newClient();
    }
    
    public static synchronized ProduitAcheterClient getInstance() {
        if (instance == null) {
            instance = new ProduitAcheterClient();
        }
        return instance;
    }
    
    public void ajouter(ProduitAchete pa) {
        try {
            Response response = client.target(URL)
                    .path("/produitAcheter")
                    .request()
                    .post(Entity.entity(pa, MediaType.APPLICATION_JSON));
            if (response.getStatus() != 200) {
                System.out.println("Error : " + response.getStatus());
            }
        } catch (ProcessingException e) {
            throw new ProcessingException("Exception : " + e);
        }
    }
    
    public void modifier(ProduitAchete pa) {
        try {
            Response response = client.target(URL)
                    .path("/produitAcheter")
                    .request()
                    .put(Entity.entity(pa, MediaType.APPLICATION_JSON));
            if (response.getStatus() != 200) {
                System.out.println("Error : " + response.getStatus());
            }
        } catch (ProcessingException e) {
            throw new ProcessingException("Erreur : " + e);
        }
    }
    
    public ProduitAchete trouver(long idp, long ida) {
        try {
            Response response = client.target(URL)
                    .path("/produitAcheter/{idp}/{ida}")
                    .resolveTemplate("idp", idp)
                    .resolveTemplate("ida", ida)
                    .request(MediaType.APPLICATION_JSON)
                    .get();
            if (response.getStatus() == Response.Status.OK.getStatusCode()) {
                return response.readEntity(ProduitAchete.class);
            }
            return null;
        } catch (ProcessingException e) {
            throw new ProcessingException("Erreur : " + e);
        }
    }
    
    public void supprimer(long idp, long ida) {
        try {
            Response response = client.target(URL)
                    .path("/produitAcheter/{idp}/{ida}")
                    .resolveTemplate("idp", idp)
                    .resolveTemplate("ida", ida)
                    .request()
                    .delete();
            if (response.getStatus() != 200) {
                System.out.println("Error : " + response.getStatus());
            }
        } catch (ProcessingException e) {
            throw new ProcessingException("Erreur : " + e);
        }
    }
    
    public List<ProduitAchete> lister() {
        try {
            Response response = client.target(URL)
                    .path("/produitAcheter")
                    .request(MediaType.APPLICATION_JSON)
                    .get();
            if (response.getStatus() == Response.Status.OK.getStatusCode()) {
                return response.readEntity(new GenericType<List<ProduitAchete>>() {
                });
            }
            System.out.println("Error : " + response.getStatus());
            return Collections.EMPTY_LIST;
        } catch (ProcessingException e) {
            throw new ProcessingException("Erreur : " + e);
        }
    }
    
    public long compter() {
        try {
            Response response = client.target(URL)
                    .path("/produitAcheter/compter")
                    .request(MediaType.TEXT_PLAIN)
                    .get();
            if (response.getStatus() == Response.Status.OK.getStatusCode()) {
                return response.readEntity(long.class);
            }
            System.out.println("Error : " + response.getStatus());
            return 0L;
        } catch (ProcessingException e) {
            throw new ProcessingException("Erreur : " + e);
        }
    }
}
