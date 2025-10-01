package com.mycompany.aula13;

import java.util.Scanner;

public class Ex2_Par {
    public static boolean ehPar(int n) {
        return n % 2 == 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        System.out.println("O número " + n + (ehPar(n) ? " é par." : " é ímpar."));
    }
}