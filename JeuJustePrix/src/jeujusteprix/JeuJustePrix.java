/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jeujusteprix;

import java.util.Random;
import java.util.Scanner;



/**
 *
 * @author abuca
 */
public class JeuJustePrix {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int justePrix = random.nextInt(100) + 1;
        int maxEssais = 7 ;
        int essaisRestants = maxEssais;
        boolean trouve = false;
        System.out.println("=== BIENVENUE AU JUSTE PRIX ===");
        System.out.println("Trouvez le juste prix entre 1 et 100 en " + maxEssais + " essais maximum.");
        while (essaisRestants > 0 && !trouve) {
            System.out.print("Proposition (" + essaisRestants + " essai(s) restant(s)) : ");
            int proposition = scanner.nextInt();
            essaisRestants--;

            if (proposition < justePrix) {
                System.out.println("C'est PLUS !");
            } else if (proposition > justePrix) {
                System.out.println("C'est MOINS !");
            } else {
                int essaisUtilises = maxEssais - essaisRestants;
                System.out.println("Bravo ! Trouvé en " + essaisUtilises + " essai(s).");
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Perdu ! Plus d'essais. Le juste prix était : " + justePrix);
        }
        scanner.close();
    }
    }
    
