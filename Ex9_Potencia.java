package com.mycompany.aula13;

import java.util.Scanner;

public class Ex9_Potencia {
    public static long potencia(int base, int expoente) {
        long resultado = 1;
        for (int i = 0; i < expoente; i++) resultado *= base;
        return resultado;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base: ");
        int b = sc.nextInt();
        System.out.print("Digite o expoente: ");
        int e = sc.nextInt();
        System.out.println(b + "^" + e + " = " + potencia(b, e));
    }
}