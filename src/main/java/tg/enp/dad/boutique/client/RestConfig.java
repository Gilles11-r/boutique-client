/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;

/**
 *
 * @author USER
 */
public final class RestConfig {
    public static final String BASE_URL = "http://localhost:8080/boutique-ws/rs";

    private static final Client CLIENT = ClientBuilder.newClient();

    private RestConfig() { }

    public static Client client() {
        return CLIENT;
    }
}
