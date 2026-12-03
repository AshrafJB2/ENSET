package com.enset.banque.service;

import com.enset.banque.model.Compte;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.math.BigDecimal;
import java.util.List;

@WebService(name = "BanqueService", targetNamespace = BanqueService.NAMESPACE)
public interface BanqueService {
    String NAMESPACE = "http://service.banque.enset.com/";

    @WebMethod(operationName = "convertirEuroEnDH")
    BigDecimal convertirEuroEnDH(@WebParam(name = "montantEuro") BigDecimal montantEuro);

    @WebMethod(operationName = "consulterCompte")
    Compte consulterCompte(@WebParam(name = "code") int code);

    @WebMethod(operationName = "consulterListeComptes")
    List<Compte> consulterListeComptes();
}
