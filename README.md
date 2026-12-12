# TP_GitHub
"""
BOURHIS--LEZIER Earine, 2A, EPF Engineering School

CONTEXTE DU PROJET

Ce 2e projet de java a été réalisé dans le cadre du module de Conception et Programmation Objet en 2ème année lors des séances de TP en binome.
L'application répond au besoin de numériser la gestion quotidienne d'un pressing : suivi de la clientèle, tarification des différentes prestations selon la catégorie des vêtements et les traitements appliqués, suivi chronologique des dépôts/retraits et persistance des données entre deux exécutions.


OBJECTIFS

Appliquer les principes d'encapsulation, d'héritage, de polymorphisme et d'abstraction à partir d'un cahier des charges et de diagrammes UML imposés.
Gérer des collections d'objets triées (clients par ordre lexicographique, dépôts par ordre chronologique) et calculer dynamiquement des tarifs à partir d'une grille à deux entrées.
Développer une interface en mode console permettant d'interagir avec l'établissement et assurer la sauvegarde des données dans des fichiers texte structurés.
Suivre l'évolution du code via un dépôt Git (historique des commits) et livrer une version fonctionnelle, commentée et indentée.


FONCTIONNALITES REALISEES

Gestion des clients : Création de clients (avec ou sans adresse électronique) identifiés de manière unique par leur nom et numéro de téléphone et insertion triée par ordre lexicographique dans l'établissement et recherche rapide.
Gestion des prestations et tarification : Hiérarchie de classes autour de la classe abstraite Prestation : Prestation Express (avec ou sans repassage), Prestation Standard (avec détachage inclus) et Prestation Intensive (majoration selon le type de tache : sueur, vin, graisse, encre) et calcul automatique du prix selon la catégorie du vêtement (A : léger, B : poids moyen, C : lourd) et la grille tarifaire de l'établissement.
Dépôts, retraits et consultations : Enregistrement des dépôts avec numérotation et horodatage automatiques (LocalDateTime), enregistrement des retraits clients et mise à jour de la date de récupération et consultation et filtrage des dépôts à une date donnée ou pour un client sur une période donnée (LocalDate).
Persistance des données : Chargement initial et sauvegarde automatique des clients et des dépôts dans des fichiers texte formatés (FileReader, BufferedReader, FileWriter).
Menu interactif en console : Navigation complète permettant d'enregistrer un dépôt, effectuer un retrait, afficher l'état de l'établissement ou lister l'historique des dépôts.


THECHNOLOGIES UTILISEES

Langage : Java
Environnement de développement : Apache NetBeans (projet Java with Ant, exécution en mode console)
Bibliothèques Java utilisées : java.time (LocalDate, LocalDateTime) pour la gestion des dates et horaires de dépôt/retrait, java.io (FileReader, BufferedReader, FileWriter) pour la lecture et l'écriture des fichiers de sauvegarde et java.util.Scanner pour les saisies interactives en console.
Gestion de versions : Git / GitHub (suivi de l'avancement du projet par commits réguliers).


HISTORIQUE DES COMMIT ET ETAT DU DEPOT

Une version fonctionnelle du projet à la date de remise.

"""