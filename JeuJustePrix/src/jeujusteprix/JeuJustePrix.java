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

        int justePrix = random.nextInt(100) + 1; // Nombre entre 1 et 100
        System.out.println("=== BIENVENUE AU JUSTE PRIX ===");
        System.out.print("Proposez un prix (entre 1 et 100) : ");
        int proposition = scanner.nextInt();

        System.out.println("Vous avez proposé : " + proposition);
        System.out.println("(Debug / test : le juste prix est " + justePrix + ")");

        scanner.close();
    }
    }
    
