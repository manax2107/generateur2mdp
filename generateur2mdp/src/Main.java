/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author manon
 */
import java.security.SecureRandom;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String caracteres = "abcdefghijklmnopqrstuvwxyz"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "0123456789"
                + "!@#$%&*?-_+=";
        Scanner clavier = new Scanner(System.in);
        SecureRandom hasard = new SecureRandom();

        System.out.print("Longueur : ");
        int longueur = Integer.parseInt(clavier.nextLine().trim());

        StringBuilder motDePasse = new StringBuilder();
        for (int i = 0; i < longueur; i++) {
            motDePasse.append(caracteres.charAt(hasard.nextInt(caracteres.length())));
        }
        System.out.println("Mot de passe : " + motDePasse);
    }
}