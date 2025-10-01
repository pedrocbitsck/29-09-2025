package com.mycompany.aula13;

import java.util.Scanner;

public class Ex4_CelsiusParaFahrenheit {
    public static double converter(double c) {
        return (c * 9.0 / 5.0) + 32;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a temperatura em Celsius: ");
        double c = sc.nextDouble();
        System.out.println("Em Fahrenheit = " + converter(c));
    }
}