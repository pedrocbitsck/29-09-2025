package com.mycompany.aula13;

import java.util.Arrays;
import java.util.Scanner;

public class Ex7_OrdenarArray {
    public static int[] ordenar(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copia);
        return copia;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos números deseja inserir? ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }
        System.out.println("Array ordenado: " + Arrays.toString(ordenar(arr)));
    }
}