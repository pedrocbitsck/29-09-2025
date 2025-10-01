package com.mycompany.aula13;

import java.util.Scanner;

public class Ex10_MaiorValor {
    public static int maior(int[] arr) {
        int m = arr[0];
        for (int n : arr) if (n > m) m = n;
        return m;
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
        System.out.println("Maior valor = " + maior(arr));
    }
}
