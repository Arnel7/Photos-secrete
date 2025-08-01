# Photos-Secretes

Une application Android de gestion de photos sécurisée développée avec Jetpack Compose.

## 📱 Fonctionnalités

- **Authentification utilisateur** : Système de connexion sécurisé
- **Galerie de photos** : Affichage et gestion des photos
- **Administration** : Interface super administrateur
- **Base de données locale** : Stockage sécurisé avec Room
- **Interface moderne** : Design Material Design avec Jetpack Compose

## 🛠️ Technologies utilisées

- **Kotlin** : Langage principal
- **Jetpack Compose** : Interface utilisateur moderne
- **Room Database** : Base de données locale
- **Material Design 3** : Design system

## 📁 Structure du projet

```
app/src/main/java/kappela/com/photos/
├── MainActivity.kt
├── data/
│   ├── dao/           # Data Access Objects
│   ├── database/      # Configuration base de données
│   └── entity/        # Entités de données
└── ui/
    ├── components/    # Composants réutilisables
    ├── screens/       # Écrans de l'application
    └── theme/         # Thème et styles
```

## 🚀 Installation

1. Cloner le projet
2. Ouvrir dans Android Studio
3. Synchroniser les dépendances Gradle
4. Lancer l'application sur un appareil ou émulateur

## 📋 Prérequis

- Android Studio Flamingo ou plus récent
- Android SDK 24 (API niveau 24) minimum
- Kotlin 1.8+

## 🔒 Permissions

L'application nécessite les permissions suivantes :
- `READ_EXTERNAL_STORAGE` : Accès aux photos existantes
- `READ_MEDIA_IMAGES` : Lecture des images (Android 13+)
- `CAMERA` : Accès à la caméra
- `WRITE_EXTERNAL_STORAGE` : Écriture de fichiers (Android 9 et antérieur)

## 🏗️ Architecture

L'application suit l'architecture MVVM (Model-View-ViewModel) recommandée par Android avec :
- **Room** pour la persistance des données
- **Jetpack Compose** pour l'interface utilisateur
- **DAO Pattern** pour l'accès aux données

## 📝 Licence

Ce projet est développé à des fins éducatives.