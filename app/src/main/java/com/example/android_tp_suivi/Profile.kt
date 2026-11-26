package com.example.android_tp_suivi

data class Project(
    val name: String,
    val description: String,
    val stack: String
)

data class Profile(
    val name: String,
    val role: String,
    val bio: String,
    val email: String,
    val location: String,
    val availability: String,
    val skills: List<String>,
    val projects: List<Project>
)

val sampleProfile = Profile(
    name = "Karim Dupont",
    role = "Développeur Android junior",
    bio = "Étudiant en développement mobile, à la recherche d'un stage de 3 mois. " +
            "J'aime construire des interfaces claires avec Jetpack Compose.",
    email = "karim.dupont@example.com",
    location = "Lyon, France",
    availability = "Disponible dès janvier",
    skills = listOf("Kotlin", "Jetpack Compose", "Material 3", "Git", "Java", "SQL"),
    projects = listOf(
        Project(
            name = "Product Explorer",
            description = "Catalogue de produits avec écran de détail et liste d'accueil.",
            stack = "Kotlin · Compose"
        ),
        Project(
            name = "Suivi d'habitudes",
            description = "Application de suivi quotidien avec rappels et statistiques simples.",
            stack = "Kotlin · Material 3"
        ),
        Project(
            name = "Gestion de notes",
            description = "Projet de cours en Java : saisie et moyenne des notes par matière.",
            stack = "Java · SQL"
        )
    )
)
