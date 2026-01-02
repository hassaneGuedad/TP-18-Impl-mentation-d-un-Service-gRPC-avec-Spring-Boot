# TP 18 : Implémentation d'un Service gRPC avec Spring Boot

Ce projet implémente un service gRPC pour la gestion de comptes bancaires en utilisant Spring Boot, gRPC, Protobuf et H2.

## Technologies Utilisées
- Spring Boot 3
- gRPC
- Protocol Buffers (Protobuf)
- Spring Data JPA
- Base de données H2 (en mémoire)
- Maven

## Configuration
Le serveur gRPC écoute sur le port `9090`.
Le serveur Web (pour la console H2) écoute sur le port `8082`.

## Comment Exécuter
```bash
mvn spring-boot:run
```

## Tester avec BloomRPC
1. Importer `src/main/proto/CompteService.proto`.
2. Utiliser l'adresse `localhost:9090`.

   
<img width="945" height="429" alt="Cap2" src="https://github.com/user-attachments/assets/c0b18e63-42a1-4a09-9899-44cc27a44d6f" />
