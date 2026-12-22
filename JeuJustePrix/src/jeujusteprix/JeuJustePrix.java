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
        System.out.println("=== BIENVENUE AU JUSTE PRIX ===");

        boolean trouve = false;
        while (!trouve) {
            System.out.print("Proposez un prix (entre 1 et 100) : ");
            int proposition = scanner.nextInt();

            if (proposition < justePrix) {
                System.out.println("C'est PLUS !");
            } else if (proposition > justePrix) {
                System.out.println("C'est MOINS !");
            } else {
                System.out.println("Bravo ! Vous avez trouvé le juste prix : " + justePrix);
                trouve = true;
            }
        }

        scanner.close();
    }
    }
    
