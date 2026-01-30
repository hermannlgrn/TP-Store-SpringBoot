# API de Boutique - Spring Boot

## 📋 Vue d'ensemble

Cette application web RESTful, construite avec **Spring Boot**, offre un système complet pour gérer des articles en boutique. Elle permet d'ajouter, consulter, mettre à jour et retirer des articles via des services web.

Le projet suit une **architecture multicouche** classique qui sépare distinctement les responsabilités :
- **Contrôleurs REST** : gestion des requêtes HTTP
- **Services métier** : logique applicative
- **Couche DAO** : persistance avec JPA

---

## 🏗️ Organisation des packages

```
com.example.TPStoreAPI
│
├── rest/                → Contrôleurs exposant l'API REST
├── bo/                  → Services et objets métier
├── dao/                 → Repositories JPA pour l'accès données
└── TpStoreApiApplication.java
```

---

## 📦 Structure de l'entité Article

Attributs disponibles :
- `id` : clé primaire générée automatiquement
- `titre` : libellé de l'article

L'identifiant unique est auto-généré via la stratégie IDENTITY de JPA :
```java
@GeneratedValue(strategy = GenerationType.IDENTITY)
```

---

## 🔌 Routes API disponibles

### Obtenir la liste complète
```
GET /article
```

### Consulter un article spécifique
```
GET /article/{id}
```

### Ajouter un nouvel article
```
POST /save
```
Corps de la requête :
```json
{
    "titre": "Mon article"
}
```

### Actualiser un article existant
```
POST /save
```
Corps de la requête :
```json
{
    "id": 1,
    "titre": "Article actualisé"
}
```

### Retirer un article
```
DELETE /delete/{id}
```

---

## 📤 Structure des réponses

Toutes les réponses suivent ce format standardisé :

```json
{
    "codeReponse": "202",
    "messageRetour": "Article created",
    "donnees": {
        "id": 1,
        "titre": "Mon article"
    }
}
```

### Codes de statut personnalisés

| Code | Description                    |
|------|--------------------------------|
| 202  | Ajout réussi                   |
| 203  | Mise à jour effectuée          |
| 404  | Ressource introuvable          |
| 703  | Erreur lors du traitement      |

---

## ⚙️ Logique métier implémentée

Le service applique ces règles :
- Quand `id == null` → création d'un nouvel article
- Quand `id != null` et présent en base → modification
- Quand `id != null` mais absent → retour erreur 404

Toute la logique applicative est centralisée dans **ArticleService**.

---

## 🚀 Démarrage de l'application

### Prérequis techniques
- Java 17 ou supérieur
- Maven installé

### Commande de lancement
```bash
mvn spring-boot:run
```

L'API sera accessible à l'adresse :
```
http://localhost:8080
```

---

## 📝 Notes

Application développée pour illustrer l'utilisation de Spring Boot avec JPA/Hibernate.

Projet réalisé par Hermann LE GURUN et Yoann VOISIN
