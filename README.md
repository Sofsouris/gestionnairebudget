

Sophie Lauth
21/01/2026


README – Gestionnaire de Budget 

Nom du projet : Gestionnaire de Budget Personnel
Langage : Java
Environnement : Eclipse IDE
Type : Application console


Description 

Ce programme est une application Java en mode console, qui permet de gérer un budget personnel. Il offre la possibilité d’enregistrer des recettes et des dépenses, de les stocker en mémoire et de consulter différentes informations financières à partir d’un menu interactif.

Le projet a été réalisé en respectant les contraintes imposées :
- utilisation de tableaux de taille fixe
- utilisation de types primitifs et de String
- utilisation d’énumérations (enum)
- aucune utilisation de collections (ArrayList, HashMap, etc.)
- aucune programmation orientée objet avancée
- gestion des erreurs de saisie utilisateur

Fonctionnalités 

Le programme propose les fonctionnalités suivantes :

1. Ajouter une opération
   - choix du type : recette ou dépense
   - saisie d’un montant strictement positif
   - choix d’une catégorie
   - saisie d’un libellé descriptif

2. Afficher le bilan
   - total des recettes
   - total des dépenses
   - solde
   - moyenne des montants
   - montant minimum et maximum
   - message d’alerte si le solde est négatif

3. Afficher l’historique
   - affichage de toutes les opérations enregistrées
   - affichage de l’index, du type, de la catégorie, du libellé et du montant

4. Filtrer l’historique
   - filtrage des opérations par catégorie

5. Rechercher une opération
   - recherche par mot-clé dans le libellé
   - affichage du nombre de résultats trouvés

6. Quitter le programme
   - fermeture de l’application

Structure du programme  

Le stockage des données est réalisé à l’aide de tableaux parallèles :
- type d’opération
- montant
- catégorie
- libellé

Un compteur permet de suivre le nombre d’opérations enregistrées. Les catégories et types d’opérations sont définis à l’aide d’énumérations.

Le programme fonctionne à l’aide :
- d’une boucle do/while pour le menu principal
- d’un switch pour le choix des actions
- de contrôles de saisie pour éviter toute erreur d’exécution

Utilisation 

1. Lancer le programme depuis Eclipse (Run).
2. Utiliser le menu affiché dans la console.
3. Saisir les choix demandés en respectant les indications.
4. Tester les différentes fonctionnalités.
5. Quitter le programme en sélectionnant l’option 0.

Remarques : toutes les saisies utilisateur sont vérifiées afin d’éviter les erreurs
(type invalide, valeurs négatives, entrées non numériques). Le programme ne doit pas planter, même en cas de saisie incorrecte.


