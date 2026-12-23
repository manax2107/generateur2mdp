/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author manon
 */
import java.security.SecureRandom;

public class Main {
    public static void main(String[] args) {
        String caracteres = "abcdefghijklmnopqrstuvwxyz"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        SecureRandom hasard = new SecureRandom();

        StringBuilder motDePasse = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            motDePasse.append(caracteres.charAt(hasard.nextInt(caracteres.length())));
        }
        System.out.println("Mot de passe : " + motDePasse);
    }
}