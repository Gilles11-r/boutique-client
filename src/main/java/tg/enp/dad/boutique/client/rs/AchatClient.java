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
import tg.enp.dad.boutique.Achat;

/**
 *
 * @author USER
 */
public class AchatClient {
    private final static String URL = "http://localhost:8080/boutique-ws/rs";
    private static AchatClient instance;
    private final Client client;
    
    private AchatClient() {
        this.client = ClientBuilder.newClient();
    }
    
    public static synchronized AchatClient getInstance() {
        if (instance == null) {
            instance = new AchatClient();
        }
        return instance;
    }
    
    public void ajouter(Achat a) {
        Response response = client.target(URL)
                .path("/produit")
                .request()
                .post(Entity.entity(a, MediaType.APPLICATION_JSON));
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public void modifier(Achat a) {
        Response response = client.target(URL)
                .path("/produit")
                .request()
                .put(Entity.entity(a, MediaType.APPLICATION_JSON));
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public Achat trouver(long id) {
        Response response = client.target(URL)
                .path("/produit/{id}")
                .resolveTemplate("id", id)
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(Achat.class);
        }
        return null;
    }
    
    public void supprimer(long id) {
        Response response = client.target(URL)
                .path("/produit/{id}")
                .resolveTemplate("id", id)
                .request()
                .delete();
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public List<Achat> lister() {
        Response response = client.target(URL)
                .path("/produit")
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(new GenericType<List<Achat>>() {});
        }
        System.out.println("Error : " + response.getStatus());
        return Collections.EMPTY_LIST;
    }
    
    public long compter() {
        Response response = client.target(URL)
                .path("/produit/compter")
                .request(MediaType.TEXT_PLAIN)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(long.class);
        }
        System.out.println("Error : " + response.getStatus());
        return 0L;
    }
}
