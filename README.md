# Maher Focus — version finale simplifiée

Application Android locale pour réduire la surcharge mentale.

## Changements de cette version

- Interface d’accueil plus légère.
- Maximum 4 tâches visibles en mode normal.
- Maximum 3 tâches visibles en mode calme / journée difficile.
- Ajout d’une date et d’une heure pour chaque tâche.
- Rappel local par tâche lorsque la date et l’heure sont remplies.
- Rappels généraux toujours limités : matin, après l’école, soir.
- Données locales avec Room. Aucun compte, aucun cloud.

## Format date et heure

Dans l’écran Nouvelle tâche :

- Date : `AAAA-MM-JJ`, exemple `2026-07-01`
- Heure : `HH:MM`, exemple `16:30`

Pour recevoir un rappel, il faut remplir la date, l’heure et activer le bouton Rappel.

## Génération APK sans Android Studio

Utiliser GitHub Actions. Le fichier est déjà inclus : `.github/workflows/build-apk.yml`.

Après upload dans GitHub, aller dans Actions > Build Maher Focus APK > attendre le rond vert > télécharger l’artifact `MaherFocus-debug-apk`.
