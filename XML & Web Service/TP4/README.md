# Service Banque SOAP avec JAX-WS

Projet Java 17 / Maven qui publie un service SOAP avec JAX-WS RI 4.0.5. Les comptes sont des donnees d'exemple en memoire.

## Operations

Le contrat expose trois operations :

- `convertirEuroEnDH(montantEuro)` : convertit un montant decimal EUR en DH et arrondit le resultat a deux decimales (`HALF_UP`). Le taux pedagogique utilise est `1 EUR = 10.80 DH` ; modifiez `TAUX_EUR_DH` dans `BanqueServiceImpl` pour en choisir un autre.
- `consulterCompte(code)` : retourne le compte correspondant, ou `null` si le code est inconnu.
- `consulterListeComptes()` : retourne les comptes d'exemple.

## Lancer le serveur

Depuis ce dossier, avec un JDK 17+ et Maven :

```powershell
mvn compile exec:java "-Dexec.mainClass=com.enset.banque.server.ServeurJaxWS"
```

Le serveur reste actif au premier plan. Son endpoint est `http://localhost:8080/BanqueWS`.

## Consulter le WSDL

Ouvrez `http://localhost:8080/BanqueWS?wsdl` dans un navigateur HTTP. Reperez notamment :

- le `targetNamespace` `http://service.banque.enset.com/` et le service `BanqueService` ;
- le port SOAP `BanqueServicePort` et son adresse ;
- les operations et leurs messages d'entree/sortie dans `portType` ;
- les types XML associes a `Compte` et aux montants `decimal`.

## Tester dans SoapUI ou Oxygen

1. Creez un projet SOAP a partir de `http://localhost:8080/BanqueWS?wsdl`.
2. Pour `convertirEuroEnDH`, envoyez par exemple `<montantEuro>100</montantEuro>` ; la reponse attendue est `1080.00`.
3. Pour `consulterCompte`, envoyez `<code>1</code>` ; un code inconnu renvoie une valeur nulle.
4. Lancez `consulterListeComptes` sans parametre pour recevoir les trois comptes.

Les requetes doivent respecter l'enveloppe SOAP, les namespaces et la structure generes a partir du WSDL importe par l'outil.

## Executer le client Java SOAP

Laissez le serveur en marche, puis ouvrez un second terminal dans ce dossier :

```powershell
mvn compile exec:java "-Dexec.mainClass=com.enset.banque.client.ClientSoap"
```

Le client utilise le WSDL publie et appelle chacune des trois operations.
