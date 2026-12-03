package com.enset.banque.client;

import com.enset.banque.model.Compte;
import com.enset.banque.service.BanqueService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.math.BigDecimal;
import java.net.URL;

public class ClientSoap {
    public static void main(String[] args) throws Exception {
        URL wsdl = new URL("http://localhost:8080/BanqueWS?wsdl");
        QName serviceName = new QName(BanqueService.NAMESPACE, "BanqueService");
        Service service = Service.create(wsdl, serviceName);
        BanqueService banque = service.getPort(BanqueService.class);

        BigDecimal montantConverti = banque.convertirEuroEnDH(new BigDecimal("100"));
        System.out.println("100 EUR = " + montantConverti + " DH");

        Compte compte = banque.consulterCompte(1);
        if (compte == null) {
            System.out.println("Compte introuvable.");
        } else {
            System.out.printf("Compte %d - %s : %s %s%n",
                    compte.getCode(), compte.getTitulaire(), compte.getSolde(), compte.getDevise());
        }

        System.out.println("Liste des comptes :");
        for (Compte element : banque.consulterListeComptes()) {
            System.out.printf("%d - %s : %s %s%n",
                    element.getCode(), element.getTitulaire(), element.getSolde(), element.getDevise());
        }
    }
}
