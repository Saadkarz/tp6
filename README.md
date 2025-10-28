# 🎓 Student Management System

## 📋 Contexte du Projet

Ce projet est une **application de gestion des étudiants** développée avec **Spring Boot**, conçue pour démontrer les bonnes pratiques de développement d'une API REST moderne. L'application permet de gérer un système CRUD complet pour les étudiants avec une architecture en couches bien structurée.

### 🎯 Objectifs Pédagogiques

Ce projet illustre les concepts suivants :
- **Architecture MVC/REST** : Séparation claire entre contrôleur, service, repository et entité
- **Spring Data JPA** : Persistance des données avec Hibernate et MySQL
- **Tests Unitaires** : Utilisation de JUnit 5 et Mockito pour tester le contrôleur de manière isolée
- **API RESTful** : Conception d'endpoints REST respectant les standards HTTP
- **Maven** : Gestion des dépendances et automatisation du build

### 💡 Cas d'Usage

L'application permet de :
- Ajouter de nouveaux étudiants dans le système
- Consulter la liste complète des étudiants
- Supprimer des étudiants par leur identifiant
- Obtenir des statistiques (nombre total d'étudiants)
- Analyser la répartition des étudiants par année de naissance

---

## 🛠️ Technologies Utilisées

| Technologie | Version | Rôle |
|-------------|---------|------|
| **Java** | 17+ | Langage de programmation |
| **Spring Boot** | 3.2.0 | Framework principal pour l'application |
| **Spring Data JPA** | Inclus | Couche d'abstraction pour la persistance |
| **Hibernate** | Inclus | Implémentation JPA (ORM) |
| **MySQL** | 8.0+ | Base de données relationnelle |
| **Maven** | 3.6+ | Gestion des dépendances et build |
| **JUnit 5** | Inclus | Framework de tests unitaires |
| **Mockito** | Inclus | Framework de mocking pour les tests |
| **Spring Boot DevTools** | Inclus | Rechargement automatique en développement |

---

## 📐 Architecture du Projet

Le projet suit une **architecture en couches** (Layered Architecture) :

```
┌─────────────────────────────────────┐
│   Couche Présentation (REST API)    │
│      StudentController.java         │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│      Couche Service (Logique)       │
│      StudentService.java            │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Couche Accès Données (Repository) │
│    StudentRepository.java           │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│        Base de Données MySQL        │
│         Table: Student              │
└─────────────────────────────────────┘
```

## 📂 Structure du Projet

```
student-management/
├── src/
│   ├── main/
│   │   ├── java/com/example/student_management/
│   │   │   ├── StudentManagementApplication.java    # Point d'entrée Spring Boot
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java          # API REST endpoints
│   │   │   ├── service/
│   │   │   │   └── StudentService.java             # Logique métier
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java          # Accès aux données
│   │   │   └── entity/
│   │   │       └── Student.java                    # Entité JPA
│   │   └── resources/
│   │       └── application.properties              # Configuration Spring
│   │
│   └── test/
│       └── java/com/example/student_management/
│           └── controller/
│               ├── StudentControllerTest.java           # Tests unitaires de base
│               └── StudentControllerAdvancedTest.java   # Tests avancés
│
├── screenshots/                                    # Captures d'écran du projet
├── pom.xml                                        # Configuration Maven
├── run.bat                                        # Script de lancement Windows
└── Student_Management_API.postman_collection.json # Collection Postman
```

### 🔍 Description des Composants

- **StudentController** : Expose les endpoints REST pour les opérations CRUD
- **StudentService** : Contient la logique métier et orchestre les appels au repository
- **StudentRepository** : Interface Spring Data JPA pour l'accès aux données
- **Student** : Entité JPA représentant un étudiant (id, nom, prenom, dateNaissance)

---

## ⚙️ Fonctionnalités

L'application offre les fonctionnalités suivantes via une API REST :

| Fonctionnalité | Description | Statut |
|----------------|-------------|--------|
| 🆕 **Créer** | Ajouter un nouvel étudiant avec nom, prénom et date de naissance | ✅ |
| 📋 **Lister** | Récupérer la liste complète de tous les étudiants | ✅ |
| 🗑️ **Supprimer** | Supprimer un étudiant par son identifiant unique | ✅ |
| 🔢 **Compter** | Obtenir le nombre total d'étudiants enregistrés | ✅ |
| 📊 **Analyser** | Grouper les étudiants par année de naissance | ✅ |

---

## 🔌 API Endpoints

### Liste des Endpoints Disponibles

| Méthode HTTP | Endpoint | Description | Codes Retour |
|--------------|----------|-------------|--------------|
| **POST** | `/students/save` | Créer un nouvel étudiant | 201 Created |
| **GET** | `/students/all` | Récupérer tous les étudiants | 200 OK |
| **GET** | `/students/count` | Compter les étudiants | 200 OK |
| **GET** | `/students/byYear` | Grouper par année de naissance | 200 OK |
| **DELETE** | `/students/delete/{id}` | Supprimer un étudiant | 204 No Content / 404 Not Found |

### Exemples de Requêtes

#### Créer un étudiant
```http
POST http://localhost:8080/students/save
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "dateNaissance": "2000-01-15"
}
```

#### Récupérer tous les étudiants
```http
GET http://localhost:8080/students/all
```

#### Supprimer un étudiant
```http
DELETE http://localhost:8080/students/delete/1
```

---

## 🗄️ Configuration de la Base de Données

### Prérequis Base de Données

1. **Installer MySQL** (version 8.0 ou supérieure)
2. **Créer la base de données** :
   ```sql
   CREATE DATABASE student_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

### Configuration Application

Modifiez le fichier `src/main/resources/application.properties` :

```properties
# Configuration MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password

# Configuration JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.properties.hibernate.format_sql=true

# Port du serveur (optionnel)
server.port=8080
```

### Options de `spring.jpa.hibernate.ddl-auto`

- **`create`** : Crée le schéma à chaque démarrage (supprime les données existantes)
- **`update`** : Met à jour le schéma sans supprimer les données ✅ (Recommandé pour développement)
- **`validate`** : Valide le schéma uniquement
- **`none`** : Aucune action

---

## 🚀 Installation et Exécution

### Étape 1 : Prérequis

Assurez-vous d'avoir installé :
- ☑️ **Java JDK 17** ou supérieur ([Télécharger](https://www.oracle.com/java/technologies/downloads/))
- ☑️ **Maven 3.6+** (inclus via Maven Wrapper)
- ☑️ **MySQL 8.0+** ([Télécharger](https://dev.mysql.com/downloads/))
- ☑️ **Postman** (optionnel, pour tester l'API)

### Étape 2 : Cloner et Configurer

```bash
# 1. Cloner le projet (ou télécharger le ZIP)
cd C:\Users\votre_nom\projets

# 2. Créer la base de données MySQL
mysql -u root -p
CREATE DATABASE student_db;
EXIT;

# 3. Configurer application.properties
# Modifier src/main/resources/application.properties avec vos identifiants MySQL
```

### Étape 3 : Compiler le Projet

```bash
# Nettoyer et compiler
mvnw.cmd clean install

# Ou simplement compiler
mvnw.cmd compile
```

### Étape 4 : Lancer l'Application

**Option A - Ligne de commande :**
```bash
mvnw.cmd spring-boot:run
```

**Option B - Script Windows :**
```bash
# Double-cliquez sur run.bat et choisissez l'option 1
run.bat
```

**Option C - Depuis votre IDE :**
- Exécutez `StudentManagementApplication.java` (méthode main)

➡️ **L'application démarre sur** : `http://localhost:8080`

---

## 🧪 Exécution des Tests

Le projet inclut **15 tests unitaires** couvrant toutes les fonctionnalités du contrôleur.

### Lancer tous les tests
```bash
mvnw.cmd test
```

### Lancer les tests de base uniquement (5 tests)
```bash
mvnw.cmd test -Dtest=StudentControllerTest
```

### Lancer les tests avancés uniquement (10 tests)
```bash
mvnw.cmd test -Dtest=StudentControllerAdvancedTest
```

### Résultat attendu
```
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

---

## 📬 Tester l'API avec Postman

### Méthode 1 : Importer la Collection Postman

1. **Démarrez l'application** : `mvnw.cmd spring-boot:run`
2. **Ouvrez Postman**
3. **Importez** : `File` → `Import` → Sélectionnez `Student_Management_API.postman_collection.json`
4. **Testez** les 5 requêtes disponibles dans la collection

### Méthode 2 : Requêtes Manuelles

Copiez-collez ces requêtes dans Postman :

#### 1. Créer un étudiant
```
POST http://localhost:8080/students/save
Content-Type: application/json

{
  "nom": "Alami",
  "prenom": "Sara",
  "dateNaissance": "2002-05-20"
}
```

#### 2. Lister tous les étudiants
```
GET http://localhost:8080/students/all
```

#### 3. Compter les étudiants
```
GET http://localhost:8080/students/count
```

#### 4. Grouper par année
```
GET http://localhost:8080/students/byYear
```

#### 5. Supprimer un étudiant
```
DELETE http://localhost:8080/students/delete/1
```

---

## 📸 Captures d'Écran

### 1️ Résultat 

<img width="1914" height="1185" alt="Screenshot 2025-10-28 150022" src="https://github.com/user-attachments/assets/b0f9c763-e179-4805-b4cb-f2b86247f3c6" />


---

### 2️⃣ Test POST - Création d'un Étudiant

<img width="1842" height="1145" alt="Screenshot 2025-10-28 150239" src="https://github.com/user-attachments/assets/4478781c-8dba-4e69-a2f7-4f9f60af9dc8" />


**Endpoint** : `POST http://localhost:8080/students/save`  
**Body (JSON)** :
```json
{
  "nom": "Dupont",
  "prenom": "Jean",
  "dateNaissance": "2000-01-15"
}
```
**Réponse** : `201 Created` avec l'objet étudiant créé (incluant l'ID généré)

---

### 3️⃣ Test GET - Liste de Tous les Étudiants

![Requête GET Postman]<img width="1790" height="1087" alt="Screenshot 2025-10-28 150323" src="https://github.com/user-attachments/assets/c5768766-f9ab-418b-a6fa-82d38c0ce1f5" />


**Endpoint** : `GET http://localhost:8080/students/all`  
**Réponse** : `200 OK` avec un tableau JSON contenant tous les étudiants

**Exemple de réponse** :
```json
[
  {
    "id": 1,
    "nom": "Dupont",
    "prenom": "Jean",
    "dateNaissance": "2000-01-15"
  },
  {
    "id": 2,
    "nom": "Alami",
    "prenom": "Sara",
    "dateNaissance": "2002-05-20"
  }
]
```

---

### 4️⃣ Test DELETE - Suppression d'un Étudiant

![Requête DELETE Postman]( <img width="1631" height="1015" alt="Screenshot 2025-10-28 150352" src="https://github.com/user-attachments/assets/16ae2267-d654-49ba-baa6-7d1bd8a6c193" />
  )

**Endpoint** : `DELETE http://localhost:8080/students/delete/{id}`  
**Exemple** : `DELETE http://localhost:8080/students/delete/1`  
**Réponse** : 
- `204 No Content` si la suppression a réussi
- `404 Not Found` si l'étudiant n'existe pas

---

## 🧪 Tests Unitaires

Le projet intègre une suite complète de **15 tests unitaires** utilisant **JUnit 5** et **Mockito**.

### Couverture des Tests

| Classe de Test | Nombre de Tests | Description |
|----------------|-----------------|-------------|
| `StudentControllerTest` | 5 tests | Tests de base des fonctionnalités CRUD |
| `StudentControllerAdvancedTest` | 10 tests | Tests avancés avec cas limites et erreurs |

### Fonctionnalités Testées

#### StudentControllerTest (Tests de Base)
✅ `testSaveStudent()` - Création d'un étudiant  
✅ `testDeleteStudent()` - Suppression réussie  
✅ `testFindAllStudents()` - Récupération de la liste  
✅ `testCountStudents()` - Comptage des étudiants  
✅ `testFindByYear()` - Groupement par année  

#### StudentControllerAdvancedTest (Tests Avancés)
✅ Vérification complète avec `verify()` de Mockito  
✅ Gestion des erreurs (404 Not Found)  
✅ Tests avec listes vides et multiples étudiants  
✅ Tests avec valeurs nulles  
✅ Tests avec `@BeforeEach` et `@DisplayName`  

### Concepts Démontrés

- **Mocking** : Simulation du service avec `@Mock` et `@InjectMocks`
- **Isolation** : Tests indépendants de la base de données
- **Assertions** : Vérification des codes HTTP et des données retournées
- **Bonnes pratiques** : Arrange-Act-Assert pattern

### Exécuter les Tests

```bash
# Tous les tests
mvnw.cmd test

# Tests de base uniquement
mvnw.cmd test -Dtest=StudentControllerTest

# Tests avancés uniquement
mvnw.cmd test -Dtest=StudentControllerAdvancedTest
```

---

## 📚 Technologies et Concepts Clés

### Spring Boot Features
- ✅ **Spring Data JPA** : Simplification de l'accès aux données
- ✅ **Spring Web** : Création d'API REST
- ✅ **Spring Boot DevTools** : Rechargement automatique
- ✅ **Spring Boot Starter Test** : Suite de tests intégrée

### Patterns & Best Practices
- 🎯 **Architecture en Couches** : Séparation des responsabilités
- 🎯 **Dependency Injection** : Gestion automatique des dépendances
- 🎯 **RESTful API** : Respect des conventions HTTP
- 🎯 **Tests Unitaires** : Couverture complète avec mocks
- 🎯 **Convention over Configuration** : Configuration minimale

---

## 📖 Documentation et Ressources

### Fichiers de Documentation
- 📄 `README.md` - Ce fichier (documentation complète)
- 📄 `Student_Management_API.postman_collection.json` - Collection Postman
- 📄 `screenshots/` - Captures d'écran des tests

### Scripts Utiles
- 🔧 `run.bat` - Menu interactif pour lancer app/tests
- 🔧 `build.bat` - Compiler le projet
- 🔧 `verify-build.bat` - Vérifier la compilation

### Ressources Externes
- [Documentation Spring Boot](https://spring.io/projects/spring-boot)
- [Guide Spring Data JPA](https://spring.io/guides/gs/accessing-data-jpa/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

---

## 👨‍💻 Auteur & Contexte

**Projet** : Travaux Pratiques - Développement d'une API REST avec Spring Boot  
**Objectif** : Démonstration des concepts de développement Java moderne avec tests  
**Date** : Octobre 2025  
**Framework** : Spring Boot 3.2.0  
**Langage** : Java 17  

---


## 🎓 Compétences Acquises

À l'issue de ce projet, les compétences suivantes sont maîtrisées :

✅ Création d'une API REST avec Spring Boot  
✅ Configuration de Spring Data JPA avec MySQL  
✅ Implémentation de tests unitaires avec JUnit 5 et Mockito  
✅ Utilisation de Maven pour la gestion de projet  
✅ Conception d'une architecture en couches  
✅ Test d'API avec Postman  
✅ Gestion des codes de statut HTTP  
✅ Bonne pratiques de développement Java  

---

**🚀 Prêt à démarrer ! Consultez la section [Installation et Exécution](#-installation-et-exécution) pour commencer.**

