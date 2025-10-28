# Guide rapide : Ajouter vos captures d'écran

## 📋 Checklist

Copiez vos captures d'écran dans le dossier `screenshots/` avec ces noms EXACTS :

- [ ] `test-results.png` - Résultat des tests unitaires (mvnw test)
- [ ] `postman-post.png` - Requête POST dans Postman
- [ ] `postman-get.png` - Requête GET dans Postman  
- [ ] `postman-delete.png` - Requête DELETE dans Postman

## 🚀 Commandes rapides pour les tests Postman

### 1. Démarrer l'application
```bash
mvnw.cmd spring-boot:run
```

### 2. Requêtes Postman à tester

#### POST - Créer un étudiant
```
POST http://localhost:8080/students/save
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "dateNaissance": "2000-01-15"
}
```

#### GET - Lister tous les étudiants
```
GET http://localhost:8080/students/all
```

#### DELETE - Supprimer un étudiant (remplacez {id} par un ID réel)
```
DELETE http://localhost:8080/students/delete/1
```

## ✅ Vérification

Une fois les 4 images ajoutées, elles apparaîtront automatiquement dans le README principal !

