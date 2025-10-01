package com.mycompany.aula13;

import java.util.Scanner;

public class Ex1_Soma {
    public static int soma(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int n1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = sc.nextInt();
        System.out.println("Soma = " + soma(n1, n2));
    }
}