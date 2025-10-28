# 🔄 Guide de renommage des captures d'écran

## 📂 État actuel

Vous avez **4 captures d'écran** dans le dossier `screenshots/` :
- Screenshot 2025-10-28 150022.png
- Screenshot 2025-10-28 150239.png
- Screenshot 2025-10-28 150323.png
- Screenshot 2025-10-28 150352.png

## ✅ Renommage requis

Vous devez les renommer pour correspondre aux noms attendus dans le README :

### 1️⃣ test-results.png
**Contenu attendu :** Résultat de l'exécution des tests Maven
- Doit montrer la sortie de `mvnw.cmd test`
- Doit afficher : "Tests run: XX, Failures: 0, Errors: 0"
- Peut être une capture de terminal ou de l'IDE

**➡️ Identifiez quelle capture montre les tests Maven et renommez-la en `test-results.png`**

---

### 2️⃣ postman-post.png
**Contenu attendu :** Requête POST dans Postman
- URL visible : `POST http://localhost:8080/students/save`
- Body JSON visible avec nom, prenom, dateNaissance
- Réponse avec code 201 Created
- Objet étudiant retourné dans la réponse

**➡️ Identifiez quelle capture montre la requête POST et renommez-la en `postman-post.png`**

---

### 3️⃣ postman-get.png
**Contenu attendu :** Requête GET dans Postman
- URL visible : `GET http://localhost:8080/students/all`
- Réponse avec code 200 OK
- Liste d'étudiants (array) dans la réponse
- Peut afficher plusieurs étudiants

**➡️ Identifiez quelle capture montre la requête GET et renommez-la en `postman-get.png`**

---

### 4️⃣ postman-delete.png
**Contenu attendu :** Requête DELETE dans Postman
- URL visible : `DELETE http://localhost:8080/students/delete/1` (ou autre ID)
- Réponse avec code 204 No Content
- Body de la réponse vide

**➡️ Identifiez quelle capture montre la requête DELETE et renommez-la en `postman-delete.png`**

---

## 🛠️ Comment renommer les fichiers

### Méthode 1 : Windows Explorer (Recommandé)
1. Ouvrez le dossier `screenshots/`
2. Pour chaque fichier :
   - Ouvrez-le pour voir son contenu
   - Identifiez ce qu'il montre (tests, POST, GET ou DELETE)
   - Clic droit → Renommer
   - Utilisez le nouveau nom correspondant

### Méthode 2 : Ligne de commande
```cmd
cd screenshots
ren "Screenshot 2025-10-28 150022.png" "test-results.png"
ren "Screenshot 2025-10-28 150239.png" "postman-post.png"
ren "Screenshot 2025-10-28 150323.png" "postman-get.png"
ren "Screenshot 2025-10-28 150352.png" "postman-delete.png"
```
⚠️ **Attention :** Assurez-vous que l'ordre correspond au contenu réel de vos captures !

---

## ✅ Vérification finale

Après le renommage, votre dossier `screenshots/` doit contenir :
```
screenshots/
├── test-results.png      ✅
├── postman-post.png      ✅
├── postman-get.png       ✅
├── postman-delete.png    ✅
├── README.md
└── INSTRUCTIONS.md
```

Une fois renommées, les images apparaîtront automatiquement dans le README principal ! 🎉

---

## 🔍 Astuce

Pour vérifier rapidement :
1. Ouvrez `README.md` dans un navigateur ou viewer Markdown
2. Les images doivent s'afficher correctement
3. Si une image ne s'affiche pas, vérifiez le nom du fichier

