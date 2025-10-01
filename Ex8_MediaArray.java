package com.mycompany.aula13;

import java.util.Scanner;

public class Ex8_MediaArray {
    public static double media(int[] arr) {
        int soma = 0;
        for (int n : arr) soma += n;
        return (double) soma / arr.length;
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
        System.out.println("Média = " + media(arr));
    }
}