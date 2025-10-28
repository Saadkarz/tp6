# Guide pour ajouter les captures d'écran

Ce dossier contient les captures d'écran des tests de l'application.

## 📸 Captures d'écran requises

Vous devez ajouter les 4 captures d'écran suivantes dans ce dossier :

### 1. test-results.png
**Description :** Résultat de l'exécution des tests unitaires
- Exécutez : `mvnw.cmd test`
- Capturez le résultat dans votre terminal ou IDE
- Montrez : "Tests run: 15, Failures: 0, Errors: 0, Skipped: 0"

### 2. postman-post.png
**Description :** Test POST dans Postman pour créer un étudiant
- **URL :** `POST http://localhost:8080/students/save`
- **Body (JSON) :**
```json
{
  "nom": "Dupont",
  "prenom": "Jean",
  "dateNaissance": "2000-01-15"
}
```
- Capturez la requête et la réponse (201 Created)

### 3. postman-get.png
**Description :** Test GET dans Postman pour récupérer tous les étudiants
- **URL :** `GET http://localhost:8080/students/all`
- Capturez la requête et la liste des étudiants retournée (200 OK)

### 4. postman-delete.png
**Description :** Test DELETE dans Postman pour supprimer un étudiant
- **URL :** `DELETE http://localhost:8080/students/delete/1`
- Capturez la requête et la réponse (204 No Content)

---

## 🛠️ Comment créer les captures d'écran

### Étape 1 : Démarrer l'application
```bash
mvnw.cmd spring-boot:run
```

### Étape 2 : Ouvrir Postman
- Créez une nouvelle collection "Student Management"
- Ajoutez les 3 requêtes (POST, GET, DELETE)

### Étape 3 : Prendre les captures
1. **Pour les tests unitaires :**
   - Exécutez `mvnw.cmd test` dans un terminal
   - Capturez la sortie avec les résultats
   - Sauvegardez comme `test-results.png`

2. **Pour Postman :**
   - Exécutez chaque requête
   - Utilisez l'outil de capture d'écran Windows (Win + Shift + S)
   - Capturez la fenêtre Postman avec la requête et la réponse visible
   - Sauvegardez dans ce dossier avec les noms appropriés

### Étape 4 : Vérifier
Les images doivent être dans ce dossier :
```
screenshots/
├── test-results.png
├── postman-post.png
├── postman-get.png
└── postman-delete.png
```

---

## 📏 Recommandations pour les captures

- **Format :** PNG (meilleure qualité)
- **Résolution :** Minimum 800x600 pixels
- **Clarté :** Assurez-vous que le texte est lisible
- **Contenu visible :**
  - URL de la requête
  - Méthode HTTP (POST, GET, DELETE)
  - Body de la requête (pour POST)
  - Réponse complète
  - Code de statut HTTP

---

## 💡 Astuce

Pour des captures d'écran professionnelles dans Postman :
1. Masquez les informations sensibles si nécessaire
2. Utilisez le mode sombre ou clair selon votre préférence
3. Assurez-vous que les panneaux importants sont visibles :
   - Params / Body / Headers
   - Response Body
   - Status code

---

## ✅ Vérification

Une fois les captures ajoutées, vérifiez dans le README.md que les images s'affichent correctement.

