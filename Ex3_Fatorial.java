package com.mycompany.aula13;

import java.util.Scanner;

public class Ex3_Fatorial {
    public static long fatorial(int n) {
        long fat = 1;
        for (int i = 2; i <= n; i++) fat *= i;
        return fat;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        System.out.println("Fatorial de " + n + " = " + fatorial(n));
    }
}