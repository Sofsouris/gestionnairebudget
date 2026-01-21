package budget;

enum TypeOperation {
    RECETTE,
    DEPENSE
}

enum Categorie {
    ALIMENTATION,
    LOYER,
    TRANSPORT,
    LOISIRS,
    AUTRE
}

public class BudgetApp {

    // Constantes et stockage
    static final int MAX_OPERATIONS = 100;
    static int nbOperations = 0;

    static TypeOperation[] types = new TypeOperation[MAX_OPERATIONS];
    static double[] montants = new double[MAX_OPERATIONS];
    static Categorie[] categories = new Categorie[MAX_OPERATIONS];
    static String[] libelles = new String[MAX_OPERATIONS];

    public static void main(String[] args) {

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int choix;

        do {
            System.out.println("=== GESTIONNAIRE DE BUDGET ===");
            System.out.println("1. Ajouter une opération");
            System.out.println("2. Afficher le bilan");
            System.out.println("3. Afficher l'historique");
            System.out.println("4. Filtrer l'historique");
            System.out.println("5. Rechercher une opération");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Saisie invalide. Veuillez entrer un nombre.");
                scanner.next();
            }

            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    ajouterOperation(scanner);
                    break;

                case 2:
                    afficherBilan();
                    break;

                case 3:
                    afficherHistorique();
                    break;

                case 4:
                    filtrerHistorique(scanner);
                    break;

                case 5:
                    rechercherOperation(scanner);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);

        System.out.println("Au revoir !");
        scanner.close();
    }

    // ==========================
    // AJOUT D'UNE OPÉRATION
    // ==========================
    static void ajouterOperation(java.util.Scanner scanner) {

        if (nbOperations >= MAX_OPERATIONS) {
            System.out.println("Le carnet est plein.");
            return;
        }

        int choixType;
        do {
            System.out.println("Type d'opération :");
            System.out.println("1. RECETTE");
            System.out.println("2. DEPENSE");
            System.out.print("Votre choix : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Saisie invalide.");
                scanner.next();
            }

            choixType = scanner.nextInt();
        } while (choixType != 1 && choixType != 2);

        TypeOperation type = (choixType == 1)
                ? TypeOperation.RECETTE
                : TypeOperation.DEPENSE;

        double montant;
        do {
            System.out.print("Montant (> 0) : ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Saisie invalide.");
                scanner.next();
            }

            montant = scanner.nextDouble();
        } while (montant <= 0);

        int choixCategorie;
        do {
            System.out.println("Catégorie :");
            Categorie[] valeurs = Categorie.values();
            for (int i = 0; i < valeurs.length; i++) {
                System.out.println((i + 1) + ". " + valeurs[i]);
            }
            System.out.print("Votre choix : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Saisie invalide.");
                scanner.next();
            }

            choixCategorie = scanner.nextInt();
        } while (choixCategorie < 1 || choixCategorie > Categorie.values().length);

        Categorie categorie = Categorie.values()[choixCategorie - 1];

        scanner.nextLine(); // vider le buffer

        String libelle;
        do {
            System.out.print("Libellé (3 à 40 caractères) : ");
            libelle = scanner.nextLine();
        } while (libelle.length() < 3 || libelle.length() > 40);

        types[nbOperations] = type;
        montants[nbOperations] = montant;
        categories[nbOperations] = categorie;
        libelles[nbOperations] = libelle;

        nbOperations++;

        System.out.println("Opération ajoutée.");
    }

    // ==========================
    // BILAN FINANCIER
    // ==========================
    static void afficherBilan() {

        double totalRecettes = 0;
        double totalDepenses = 0;
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;

        for (int i = 0; i < nbOperations; i++) {
            if (types[i] == TypeOperation.RECETTE) {
                totalRecettes += montants[i];
            } else {
                totalDepenses += montants[i];
            }

            if (montants[i] < min) min = montants[i];
            if (montants[i] > max) max = montants[i];
        }

        double solde = totalRecettes - totalDepenses;
        double moyenne = (nbOperations > 0) ? (totalRecettes + totalDepenses) / nbOperations : 0;

        System.out.println("--- BILAN ---");
        System.out.println("Total recettes : " + totalRecettes + " €");
        System.out.println("Total dépenses : " + totalDepenses + " €");
        System.out.println("Solde : " + solde + " €");
        System.out.println("Moyenne : " + moyenne + " €");

        if (nbOperations > 0) {
            System.out.println("Min : " + min + " €");
            System.out.println("Max : " + max + " €");
        }

        if (solde < 0) {
            System.out.println("⚠️ Attention : solde négatif !");
        } else {
            System.out.println("✔️ Compte sain.");
        }
    }

    // ==========================
    // HISTORIQUE
    // ==========================
    static void afficherHistorique() {

        if (nbOperations == 0) {
            System.out.println("Aucune opération.");
            return;
        }

        for (int i = 0; i < nbOperations; i++) {
            System.out.println(
                    "[" + i + "] " +
                    types[i] + " | " +
                    categories[i] + " | " +
                    libelles[i] + " | " +
                    montants[i] + " €"
            );
        }
    }

    // ==========================
    // FILTRAGE
    // ==========================
    static void filtrerHistorique(java.util.Scanner scanner) {

        System.out.println("Filtrer par catégorie :");
        Categorie[] valeurs = Categorie.values();
        for (int i = 0; i < valeurs.length; i++) {
            System.out.println((i + 1) + ". " + valeurs[i]);
        }

        int choix;
        do {
            System.out.print("Votre choix : ");
            while (!scanner.hasNextInt()) {
                scanner.next();
            }
            choix = scanner.nextInt();
        } while (choix < 1 || choix > valeurs.length);

        Categorie filtre = valeurs[choix - 1];

        for (int i = 0; i < nbOperations; i++) {
            if (categories[i] == filtre) {
                System.out.println(
                        "[" + i + "] " +
                        types[i] + " | " +
                        libelles[i] + " | " +
                        montants[i] + " €"
                );
            }
        }
    }

    // ==========================
    // RECHERCHE
    // ==========================
    static void rechercherOperation(java.util.Scanner scanner) {

        scanner.nextLine(); // vider buffer
        System.out.print("Mot-clé (min 3 caractères) : ");
        String motCle = scanner.nextLine().toLowerCase();

        if (motCle.length() < 3) {
            System.out.println("Mot-clé trop court.");
            return;
        }

        int compteur = 0;

        for (int i = 0; i < nbOperations; i++) {
            if (libelles[i].toLowerCase().contains(motCle)) {
                System.out.println(
                        "[" + i + "] " +
                        types[i] + " | " +
                        categories[i] + " | " +
                        libelles[i] + " | " +
                        montants[i] + " €"
                );
                compteur++;
            }
        }

        System.out.println("Résultats trouvés : " + compteur);
    }
}
