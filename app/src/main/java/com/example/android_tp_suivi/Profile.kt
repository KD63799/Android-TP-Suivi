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
    name = "Amir N.",
    role = "Développeur full-stack",
    bio = "Développeur mobile et web, j'aime construire des produits complets, " +
            "de l'interface à l'infrastructure.",
    email = "kd63799@gmail.com",
    location = "Marseille, France",
    availability = "Actuellement en poste",
    skills = listOf("Kotlin", "SwiftUI", "NestJS", "React TS", "DevOps"),
    projects = listOf(
        Project(
            name = "Indet",
            description = "Plateforme de blog pour les artistes indépendants.",
            stack = "React · NestJS"
        ),
        Project(
            name = "Port Sniffer",
            description = "Outil d'analyse des ports réseau ouverts.",
            stack = "Rust"
        ),
        Project(
            name = "AIPM",
            description = "Gestionnaire de prompts IA.",
            stack = "NestJS"
        )
    )
)
