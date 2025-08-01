DOCUMENTATION DU CODE - PHOTOS GALLERY APP
==========================================

STRUCTURE DE L'APPLICATION
--------------------------

1. BASE DE DONNÉES (package data)
   - User.kt : Entité utilisateur (id, loginId, password, role)
   - Photo.kt : Entité photo (id, userId, imagePath, name, dateAdded)
   - UserDao.kt : Interface d'accès aux données utilisateurs
   - PhotoDao.kt : Interface d'accès aux données photos
   - PhotosDatabase.kt : Configuration base de données Room

2. INTERFACES UTILISATEUR (package ui/screens)
   - LoginScreen.kt : Écran de connexion avec gestion d'erreurs
   - SuperAdminScreen.kt : Interface admin pour gérer les utilisateurs
   - GalleryScreen.kt : Interface utilisateur pour galerie photos

3. COMPOSANTS (package ui/components)
   - AddUserDialog.kt : Dialog pour ajouter un utilisateur

4. ACTIVITÉ PRINCIPALE
   - MainActivity.kt : Gestion navigation, permissions, sélection photos

FONCTIONNALITÉS
---------------

AUTHENTIFICATION
- Connexion avec loginId/password
- Rôles : "superadmin" et "user"
- Compte par défaut : admin/admin123
- Messages d'erreur pour identifiants incorrects

INTERFACE SUPERADMIN
- Voir tous les utilisateurs
- Ajouter utilisateur (username + password personnalisés)
- Supprimer utilisateurs (sauf superadmin)
- Dialog de confirmation pour suppressions
- Alerte de succès après ajout utilisateur

INTERFACE UTILISATEUR
- Galerie photos personnelle (isolation par utilisateur)
- Ajouter photos depuis galerie téléphone
- Supprimer photos avec confirmation
- Affichage responsive (2/3 colonnes selon écran)
- Alerte de succès après ajout photo

DESIGN
------

RESPONSIVE
- Design adaptatif selon taille écran
- 2 colonnes sur téléphone, 3 sur tablette
- Interface optimisée pour status bar

MODERNE
- Dégradés de couleurs
- Cards avec coins arrondis
- Icons Material Design
- Animations fluides
- Transparences et ombres

SÉCURITÉ
--------

PERMISSIONS
- READ_MEDIA_IMAGES (Android 13+)
- READ_EXTERNAL_STORAGE (Android 12-)
- CAMERA (pour extensions futures)
- Demande automatique au démarrage

ISOLATION DONNÉES
- Chaque utilisateur voit uniquement ses photos
- Clés étrangères pour intégrité référentielle
- Suppression en cascade (user supprimé = photos supprimées)

TECHNOLOGIES UTILISÉES
---------------------

- Kotlin 100%
- Jetpack Compose (UI moderne)
- Room Database (SQLite)
- Coil (chargement images)
- Material Design 3
- Coroutines (opérations asynchrones)

ARCHITECTURE
------------

- MVVM pattern
- Repository pattern avec Room
- Composition over inheritance
- State management avec remember/mutableStateOf
- Lifecycle-aware components

POINTS TECHNIQUES IMPORTANTS
----------------------------

1. Gestion des permissions runtime
2. Sélection d'images avec ActivityResultContract
3. Navigation conditionnelle selon rôle utilisateur
4. State management global dans MainActivity
5. Design system cohérent avec couleurs définies
6. Gestion des erreurs et feedback utilisateur

AMÉLIORATIONS POSSIBLES
-----------------------

- Chiffrement des mots de passe
- Authentification biométrique
- Synchronisation cloud
- Édition photos intégrée
- Partage de photos entre utilisateurs
- Backup/restore données
- Mode sombre/clair
- Notifications push

STRUCTURE DES FICHIERS
---------------------

app/src/main/java/kappela/com/photos/
├── MainActivity.kt (Point d'entrée)
├── data/
│   ├── entity/
│   │   ├── User.kt
│   │   └── Photo.kt
│   ├── dao/
│   │   ├── UserDao.kt
│   │   └── PhotoDao.kt
│   └── database/
│       └── PhotosDatabase.kt
└── ui/
    ├── screens/
    │   ├── LoginScreen.kt
    │   ├── SuperAdminScreen.kt
    │   └── GalleryScreen.kt
    ├── components/
    │   └── AddUserDialog.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt

Ce code respecte les bonnes pratiques Android et Kotlin, avec une architecture claire et maintenable.