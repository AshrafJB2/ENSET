package com.enset.banque.service;

import com.enset.banque.model.Compte;
import jakarta.jws.WebService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@WebService(
        endpointInterface = "com.enset.banque.service.BanqueService",
        serviceName = "BanqueService",
        portName = "BanqueServicePort",
        targetNamespace = BanqueService.NAMESPACE
)
public class BanqueServiceImpl implements BanqueService {
    private static final BigDecimal TAUX_EUR_DH = new BigDecimal("10.80");
    private static final List<Compte> COMPTES = List.of(
            new Compte(1, "Client 1", new BigDecimal("12000.00"), "DH"),
            new Compte(2, "Client 2", new BigDecimal("8500.50"), "DH"),
            new Compte(3, "Client 3", new BigDecimal("15400.75"), "DH")
    );

    @Override
    public BigDecimal convertirEuroEnDH(BigDecimal montantEuro) {
        if (montantEuro == null || montantEuro.signum() < 0) {
            throw new IllegalArgumentException("Le montant en euros doit etre positif ou nul.");
        }
        return montantEuro.multiply(TAUX_EUR_DH).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public Compte consulterCompte(int code) {
        return COMPTES.stream()
                .filter(compte -> compte.getCode() == code)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Compte> consulterListeComptes() {
        return COMPTES;
    }
}
