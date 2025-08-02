package com.Estudo.Brito;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Insira um número: ");
        int checkNumber = leitor.nextInt();

        boolean ponteiro = true;
        if (checkNumber <= 1) {
            System.out.println(checkNumber + " Não é primo");
            return;
        }
        for (int i = 2; i < checkNumber; i++) {
            if (checkNumber % i == 0) {
                ponteiro = false;
                break;
            }

        }
        if (!ponteiro) {
            System.out.println(checkNumber + " Não é primo");
        } else {
            System.out.println(checkNumber + " É primo");
        }

    }
}