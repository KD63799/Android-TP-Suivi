# Profil développeur – Compose UI

Application Android qui présente le profil d'un développeur full-stack : présentation, compétences, projets et zone de contact. Les données sont locales et écrites directement dans le code Kotlin (`Profile.kt`), sans API ni stockage.

## Capture d'écran

![Écran du profil](screenshots/profile.png)

## Composants Compose utilisés

- `Text` : nom, rôle, description, titres de section, projets
- `Image` : avatar placeholder (icône `Person`)
- `Icon` : badge de disponibilité sur l'avatar et icônes des champs de contact
- `Card` : une `ProjectCard` par projet
- `Button` : action « Contacter » (callback vide pour l'instant)
- `OutlinedTextField` en lecture seule : email, localisation, disponibilité
- `Surface` : en-tête du profil, avatar et chips de compétences
- `Scaffold` : structure de l'écran dans `MainActivity`

Les éléments de liste sont des composables réutilisables : `SkillChip` et `ProjectCard`.

## Layouts utilisés

- `Column` : empilement vertical de l'en-tête, des cartes et de la zone de contact
- `Row` : nom du projet et technologies alignés sur une même ligne dans `ProjectCard`
- `Box` : avatar avec le badge superposé en bas à droite
- `Spacer` : espaces dans l'en-tête
- `Surface` : zones visuelles qui reprennent les couleurs du thème

## Listes

L'écran est un `LazyColumn` qui contient les sections les unes sous les autres. Les projets sont affichés avec `items(profile.projects)`, chaque projet utilisant une `ProjectCard`. Les compétences sont dans un `LazyRow` horizontal imbriqué dans la colonne, avec un `SkillChip` par compétence. Les deux listes viennent de `sampleProfile`, donc ajouter une compétence ou un projet ne demande de modifier que les données.

## Thème

- **Couleurs** : palette teal avec un accent ambre, définie dans `Color.kt` et branchée dans `lightColorScheme` et `darkColorScheme` (`Theme.kt`). Les composables n'utilisent que `MaterialTheme.colorScheme`, aucune couleur en dur, ce qui permet de basculer automatiquement entre clair et sombre.
- **Couleur dynamique désactivée** : pour garder la même identité visuelle quel que soit le téléphone.
- **Typographie** : `MaterialTheme.typography` redéfinit `headlineMedium`, `titleMedium`, `bodyLarge` et `labelLarge` pour avoir une hiérarchie lisible (nom, titres, texte, chips).
- **Formes** : `MaterialTheme.shapes` (`Shape.kt`) avec des coins arrondis de 8, 16 et 28 dp, utilisés par les chips, les cartes et l'en-tête.
- **Rendu clair / sombre** : deux previews, `ProfileScreenLightPreview` et `ProfileScreenDarkPreview`.

## Quelles notions du chapitre Compose UI avez-vous réutilisées ?

J'ai réutilisé les composants de base (`Text`, `Button`, `Icon`, `Image`, `Card`, `OutlinedTextField`), les layouts (`Column`, `Box`, `Spacer`, `Surface`), les listes paresseuses (`LazyColumn`, `LazyRow`) avec des composables d'élément réutilisables, et Material Design 3 avec un `ColorScheme`, une `Typography` et des `Shapes` personnalisés pour les modes clair et sombre. Je me suis aussi servi des paramètres `modifier` et des callbacks (`onContactClick`) vus dans le premier devoir.
