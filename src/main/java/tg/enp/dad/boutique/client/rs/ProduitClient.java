/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.rs;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.LinkedList;
import java.util.List;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.service.ProduitService;

/**
 *
 * @author USER
 */
public class ProduitClient {
    
    private static ProduitClient instance  = null;
    private final Client client = ClientBuilder.newClient();
    private static String URL = "http://localhost:8080/boutique-ws/rs" ;
    private WebTarget target = client.target(URL).path("/produit");
    
    private List<Produit> liste;
    
    private ProduitClient(){
       this.liste = new LinkedList<>();
    }
    
    public synchronized static ProduitClient getInstance(){
        if(instance == null){
            instance = new ProduitClient();
       }
        return instance;
    }
    
    public void status(Response response){
        if (response.getStatusInfo().getFamily() != Response.Status.Family.SUCCESSFUL) {
            throw new IllegalStateException("Erreur du service web : " + response.getStatus());
        }
    }
    
    //ajouter produut
    public void ajouter(Produit p){
        try{
            Response response = target
                .path("/ajouter")
                .request()
                .post(Entity.entity(p, MediaType.APPLICATION_JSON));
        status(response);
        }catch(ProcessingException e){
            throw new ProcessingException(" Erreur : " + e);
        }
    }
    
    //modifier produit
    
    public void modifier(Produit p){
        try{
            Response response = target
                .path("/modifier")
                .request()
                .put(Entity.entity(p, MediaType.APPLICATION_JSON));
        status(response);
        }catch(ProcessingException e){
            throw new ProcessingException("Erreur : " + e);
        }
    }
    
    //trouver un produit
    
    public Produit trouver(long id){
        Response response = target
                .path("/trouver")
                .path("/{id}")
                .request(MediaType.APPLICATION_JSON)
                .get();
        if(response.getStatus() == Response.Status.OK.getStatusCode()){
            return response.readEntity(Produit.class);
        }
        return null;
    }
    
    //suprimer un produit
    public void supprimer(long id){
        try{
            Response response = target
                .path("/{id}")
                .request(MediaType.APPLICATION_JSON)
                .delete();
        if(response.getStatus() != 200 && response.getStatus() != 204){
            System.out.println("Error : " + response.getStatus());
        }
        }catch(ProcessingException e){
            throw new ProcessingException("Erreur : ");
        }
    }
    //compter le nombre de produit
    
        
    //lister tous les produits
    
    public List<Produit> lister(){
        try{
            Response response = target
                .path("/lister")
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatusInfo().getFamily() != Response.Status.Family.SUCCESSFUL) {
            throw new IllegalStateException("Erreur du service web : " + response.getStatus());
        }
        return response.readEntity(new GenericType<List<Produit>>() {});
        }catch(ProcessingException e){
            throw new ProcessingException("Erreur : " + e);
        }
    }
    
}
