package com.enset.banque.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "compte", propOrder = {"code", "titulaire", "solde", "devise"})
public class Compte {
    private int code;
    private String titulaire;
    private BigDecimal solde;
    private String devise;

    public Compte() {
    }

    public Compte(int code, String titulaire, BigDecimal solde, String devise) {
        this.code = code;
        this.titulaire = titulaire;
        this.solde = solde;
        this.devise = devise;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }
}
