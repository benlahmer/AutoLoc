# AutoLoc - Plateforme de gestion de location de véhicules multi-agences

## 📝 Objectifs du projet
AutoLoc est une application web permettant de gérer la location de véhicules au sein de plusieurs agences. Elle vise à centraliser les réservations, le suivi des véhicules et la gestion des clients.

## 👥 Acteurs identifiés (Séance 1)
Voici les différents acteurs du système et leurs rôles :

*   **Client** : Peut consulter le catalogue des véhicules, effectuer des réservations et gérer son profil.
*   **Agent d'agence** : Gère les locations et les retours de véhicules au sein de son agence.
*   **Responsable d'agence** : Supervise les opérations, gère le parc de véhicules et les agents de son agence.
*   **Administrateur** : Gère l'ensemble du système, les agences, les utilisateurs et les paramètres globaux.

## 🛠️ Stack technique (prévisionnelle)
*   **Langage / Build** : Java 17+, Maven
*   **Framework** : Spring Boot, Spring Data JPA, Spring MVC
*   **Base de données** : MySQL (développement), H2 (tests)
*   **Outils** : IntelliJ IDEA Ultimate, Postman, Git/GitHub

# Atelier Vehicule_DTO_Validator_Keywords

## Questions de réflexion

### Q2. Pourquoi utiliser le Mapper dans le Service plutôt que dans le Controller ?

Le mapping entre les entités et les DTO doit être effectué dans la couche Service afin de respecter l'architecture en couches. Cela permet également de convertir les données pendant que le contexte de persistance est encore ouvert et d'éviter les erreurs LazyInitializationException.

### Q3. Pourquoi utiliser les annotations de validation dans le DTO plutôt que dans l'entité ?

Les validations sont placées dans le DTO pour contrôler les données reçues depuis l'utilisateur sans imposer les mêmes contraintes à l'entité métier. Cela sépare la validation des entrées de la logique de persistance et rend l'application plus flexible.
