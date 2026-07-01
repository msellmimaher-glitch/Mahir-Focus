# Étapes GitHub finales — sans Android Studio

## 1. Créer un dépôt propre

Sur GitHub :

1. Cliquer sur **New**.
2. Nommer le dépôt : `MaherFocusFinal`.
3. Laisser **Public** ou choisir **Private**.
4. Cliquer sur **Create repository**.

## 2. Décompresser le ZIP

1. Télécharger `MaherFocus_FINAL_SIMPLE_RAPPELS.zip`.
2. Clic droit > **Extraire tout**.
3. Ouvrir le dossier extrait.
4. Ouvrir le dossier du projet jusqu’à voir exactement :

```text
.github
app
build.gradle.kts
gradle.properties
settings.gradle.kts
README.md
```

C’est ce niveau qu’il faut envoyer.

## 3. Envoyer les fichiers dans GitHub

Dans le dépôt GitHub vide :

1. Cliquer sur **uploading an existing file**.
2. Sélectionner tout le contenu du dossier du projet : `.github`, `app`, `build.gradle.kts`, `gradle.properties`, `settings.gradle.kts`, etc.
3. Glisser dans GitHub.
4. Cliquer sur **Commit changes**.

Règle importante : si tu vois `AddTaskScreen.kt` directement sur la première page GitHub, c’est mauvais. Il doit être caché dans `app/src/main/...`.

## 4. Générer l’APK

1. Cliquer sur **Actions**.
2. Cliquer sur **Build Maher Focus APK**.
3. Attendre le rond vert.
4. Ouvrir la tentative verte.
5. Télécharger **MaherFocus-debug-apk** dans la section **Artifacts**.
6. Décompresser le fichier téléchargé.
7. Installer `app-debug.apk` sur le téléphone Android.

## 5. Installer sur Android

Sur le téléphone :

1. Envoyer `app-debug.apk` sur le téléphone.
2. Ouvrir le fichier.
3. Accepter l’installation depuis source inconnue si Android le demande.
4. Accepter la permission de notification pour que les rappels fonctionnent.
