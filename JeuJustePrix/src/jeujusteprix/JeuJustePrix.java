/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jeujusteprix;

import java.util.Random;
import java.util.Scanner;

public class JeuJustePrix {

    private static int lireProposition(Scanner scanner) {
        while (true) {
            System.out.print("Proposez un prix (entre 1 et 100) : ");
            if (scanner.hasNextInt()) {
                int valeur = scanner.nextInt();
                scanner.nextLine(); // Consomme le retour à la ligne
                if (valeur >= 1 && valeur <= 100) {
                    return valeur;
                }
                System.out.println("Veuillez entrer un nombre compris entre 1 et 100.");
            } else {
                System.out.println("Entrée invalide : veuillez saisir un nombre entier.");
                scanner.nextLine(); // Vide la saisie invalide
            }
        }
    }

    private static void jouerPartie(Random random, Scanner scanner) {
        int justePrix = random.nextInt(100) + 1;
        int maxEssais = 7;
        int essaisRestants = maxEssais;
        boolean trouve = false;

        System.out.println("\nLe juste prix est caché entre 1 et 100. Vous avez " + maxEssais + " essais !");

        while (essaisRestants > 0 && !trouve) {
            System.out.println("Essais restants : " + essaisRestants);
            int proposition = lireProposition(scanner);
            essaisRestants--;

            if (proposition < justePrix) {
                System.out.println("C'est PLUS !\n");
            } else if (proposition > justePrix) {
                System.out.println("C'est MOINS !\n");
            } else {
                int essaisUtilises = maxEssais - essaisRestants;
                System.out.println("Bravo ! Vous avez trouvé le juste prix (" + justePrix + ") en " + essaisUtilises + " essai(s) !");
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Dommage, vous n'avez plus d'essais. Le juste prix était : " + justePrix);
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BIENVENUE AU JUSTE PRIX ===");
        boolean continuer = true;

        while (continuer) {
            jouerPartie(random, scanner);
            System.out.print("\nVoulez-vous rejouer ? (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            if (!reponse.equals("o") && !reponse.equals("oui")) {
                continuer = false;
            }
        }

        System.out.println("Merci d'avoir joué !");
        scanner.close();
    }
}

    
