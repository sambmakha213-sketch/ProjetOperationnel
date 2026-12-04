# ProjetOperationnel

## Présentation du projet

Ce projet consiste à développer une API REST avec Spring Boot pour la gestion des commandes qui a pour but de gérer les clients, les produits et les commandes.

L'application utilise MySQL pour enregistrer les informations et permet de consulter et d'ajouter des données à travers différentes routes API.

## Outils utilisés

- Java JDK 21
- IntelliJ IDEA Community Edition
- Spring Boot
- Maven
- MySQL avec XAMPP
- Postman pour tester les routes

## Installation et lancement

1. Installer le JDK 21 et IntelliJ IDEA.
2. Ouvrir le dossier `ProjetOperationnel` dans IntelliJ IDEA.
3. Vérifier que le JDK 21 est sélectionné dans les paramètres du projet.
4. Charger les dépendances Maven à partir du fichier `pom.xml`.
5. Ouvrir XAMPP et démarrer MySQL.
6. Lancer la classe `ProjetOperationnelApplication.java`.

La base de données `projet_operationnel` est créée automatiquement si elle n'existe pas, selon la configuration de l'application. Hibernate permet également de créer ou de mettre à jour les tables.

## Fonctionnalités

L'API permet de :

- Ajouter et consulter des clients.
- Ajouter et consulter des produits.
- Enregistrer et consulter des commandes.
- Associer chaque commande à un client.
- Enregistrer les produits et leurs quantités dans les détails d'une commande.

## Routes de l'API

### Clients

- `POST /api/v1/clients` : ajouter un client.
- `GET /api/v1/clients` : afficher la liste des clients.
- `GET /api/v1/clients/{id}` : afficher un client par son identifiant.

### Produits

- `POST /api/v1/products` : ajouter un produit.
- `GET /api/v1/products` : afficher la liste des produits.
- `GET /api/v1/products/{id}` : afficher un produit par son identifiant.

### Commandes

- `POST /api/v1/orders` : enregistrer une commande.
- `GET /api/v1/orders` : afficher les commandes.
- `GET /api/v1/orders/{id}` : afficher une commande par son identifiant.

## Tests avec Postman

Pour tester l'API, utiliser Postman avec la méthode POST et sélectionner `Body > raw > JSON`.

**Ajouter un client :**

```json
{
  "firstname": "Awa",
  "lastname": "Diop",
  "email": "awa.diop@example.com"
}
```

**Ajouter un produit :**

```json
{
  "name": "Clavier",
  "price": 15000
}
```

**Créer une commande :**

```json
{
  "clientId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

Les identifiants utilisés pour créer une commande doivent correspondre à des clients et des produits déjà enregistrés.

## Base de données

La base utilisée est `projet_operationnel`.

Les principales tables sont :

- `client`
- `product`
- `orders`
- `order_details`

Les informations concernant les qugit --versionantités et les prix des produits commandés sont enregistrées dans `order_details`.

## Remarque

La classe `Order` représente la commande et contient notamment sa date et le client associé. Les informations sur les produits commandés, leurs prix et leurs quantités sont gérées dans la classe `OrderDetails`.
