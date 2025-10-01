package com.mycompany.aula13;

import java.util.Scanner;

public class Ex6_Palindromo {
    public static boolean ehPalindromo(String texto) {
        texto = texto.toLowerCase().replaceAll("\\s+", "");
        String invertida = new StringBuilder(texto).reverse().toString();
        return texto.equals(invertida);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma palavra: ");
        String txt = sc.nextLine();
        System.out.println("É palíndromo? " + ehPalindromo(txt));
    }
}