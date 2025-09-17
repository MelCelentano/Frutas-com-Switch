package com.mycompany.frutas2;

import java.util.Scanner;

public class Frutas {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Escolha uma fruta:");
            System.out.println("1 - Maçã");
            System.out.println("2 - Banana");
            System.out.println("3 - Laranja");
            System.out.print("Digite um número de 1 a 3: ");

            int numero = sc.nextInt();

            switch (numero) {
                case 1 -> System.out.println("Maçã");
                case 2 -> System.out.println("Banana");
                case 3 -> System.out.println("Laranja");
                default -> System.out.println("Fruta inválida");
            }

        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
        }
    }
}
