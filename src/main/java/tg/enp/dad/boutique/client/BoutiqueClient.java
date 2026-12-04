/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tg.enp.dad.boutique.client;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import tg.enp.dad.boutique.Produit;

/**
 *
 * @author USER
 */
public class BoutiqueClient {
    
    private static final String URL = "http://localhost:8080/boutique-ws/rs";

    public static void main(String[] args) {
        //étape 1 : création d'un client
        Client client = ClientBuilder.newClient();
        
        //étape 2 : créer et executer la requête vers le service web
        Response response = client.target(URL)
                .path("/produit")
                .path("/lister")
                .request()
                .get();
        
        //étape 3 : exploiter la reponse
//        System.out.println("Statut : " + response.getStatus());
//        String corps = response.readEntity(String.class);
//        System.out.println("Corps : " + corps);
        
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
            return ;
        }
        
        List<Produit> liste = response.readEntity(new GenericType<List<Produit>>() {});
        
        for (Produit produit : liste) {
            System.out.println(produit);
        }
    }
}
