package com.enset.banque.server;

import com.enset.banque.service.BanqueService;
import com.enset.banque.service.BanqueServiceImpl;
import jakarta.xml.ws.Endpoint;

public class ServeurJaxWS {
    private static final String ADRESSE = "http://localhost:8080/BanqueWS";

    public static void main(String[] args) {
        Endpoint endpoint = Endpoint.publish(ADRESSE, new BanqueServiceImpl());
        Runtime.getRuntime().addShutdownHook(new Thread(endpoint::stop));
        System.out.println("Service Banque disponible : " + ADRESSE);
        System.out.println("WSDL : " + ADRESSE + "?wsdl");
        System.out.println("Namespace : " + BanqueService.NAMESPACE);
    }
}
