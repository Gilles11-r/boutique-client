/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.rs;

import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import tg.enp.dad.boutique.Categorie;

/**
 *
 * @author USER
 */
public class CategorieClient {
    private final static String URL = "http://localhost:8080/boutique-ws/rs";
    private static CategorieClient instance;
    private final Client client;
    
    private CategorieClient() {
        this.client = ClientBuilder.newClient();
    }
    
    public static synchronized CategorieClient getInstance() {
        if (instance == null) {
            instance = new CategorieClient();
        }
        return instance;
    }
    
    public void ajouter(Categorie c) {
        Response response = client.target(URL)
                .path("/Categorie")
                .request()
                .post(Entity.entity(c, MediaType.APPLICATION_JSON));
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public void modifier(Categorie c) {
        Response response = client.target(URL)
                .path("/Categorie")
                .request()
                .put(Entity.entity(c, MediaType.APPLICATION_JSON));
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public Categorie trouver(long id) {
        Response response = client.target(URL)
                .path("/Categorie/{id}")
                .resolveTemplate("id", id)
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(Categorie.class);
        }
        return null;
    }
    
    public void supprimer(long id) {
        Response response = client.target(URL)
                .path("/Categorie/{id}")
                .resolveTemplate("id", id)
                .request()
                .delete();
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public List<Categorie> lister() {
        Response response = client.target(URL)
                .path("/Categorie")
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(new GenericType<List<Categorie>>() {});
        }
        System.out.println("Error : " + response.getStatus());
        return Collections.EMPTY_LIST;
    }
    
    public long compter() {
        Response response = client.target(URL)
                .path("/Categorie/compter")
                .request(MediaType.TEXT_PLAIN)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(long.class);
        }
        System.out.println("Error : " + response.getStatus());
        return 0L;
    }
}
