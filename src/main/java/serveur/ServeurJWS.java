package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8085/";
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service web Calculatrice publié à l'adresse : " + url);
    }
}
