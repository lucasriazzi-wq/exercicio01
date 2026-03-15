// Nome: Lucas Riazzi Silva Oliveira
// Matrícula: 1261944618

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        int numA;
        int numB;

        Scanner entrada = new Scanner(System.in);

        System.out.println("\nPrograma para realizar as operações básicas\n");

        System.out.print("Digite o primeiro número: ");
        numA = entrada.nextInt();
        System.out.println();

        System.out.print("Digite o segundo número: ");
        numB = entrada.nextInt();
        System.out.println();
        
        double soma = numA + numB;
        double subtracao = numA - numB;
        double multiplicacao = numA * numB;
        double divisao = (double) numA / numB; 

        System.out.println("Resultado da soma: " + soma);
        System.out.println("Resultado da subtração: " + subtracao);
        System.out.println("Resultado da multiplicação: " + multiplicacao);
        System.out.println("Resultado da divisão: " + divisao);

        entrada.close();
    }
}