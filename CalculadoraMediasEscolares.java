package praticas;

import java.util.Scanner;

public class CalculadoraMediasEscolares {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Calculadora de Médias Escolares (8 Notas Anuais) ---");


        double[] notas = new double[8];


        for (int i = 0; i < 8; i++) {
            System.out.printf("Digite a %dª nota anual: ", i + 1);

            if (scanner.hasNextDouble()) {
                notas[i] = scanner.nextDouble();
            } else {
                System.err.println("Entrada inválida. Por favor, digite um número.");
                scanner.next();
            }
        }

        scanner.close();

        double mediaBim1 = (notas[0] + notas[1]) / 2.0;

        double mediaBim2 = (notas[2] + notas[3]) / 2.0;

        double mediaBim3 = (notas[4] + notas[5]) / 2.0;

        double mediaBim4 = (notas[6] + notas[7]) / 2.0;

        double mediaSem1 = (mediaBim1 + mediaBim2) / 2.0;

        double mediaSem2 = (mediaBim3 + mediaBim4) / 2.0;

        double mediaFinal = (mediaSem1 + mediaSem2) / 2.0;

        System.out.println("\n--- Relatório de Médias Anuais ---");
        System.out.printf("1º Bimestre: %.2f\n", mediaBim1);
        System.out.printf("2º Bimestre: %.2f\n", mediaBim2);
        System.out.printf("   Média do 1º Semestre: %.2f\n", mediaSem1);
        System.out.println("------------------------------------");

        System.out.printf("3º Bimestre: %.2f\n", mediaBim3);
        System.out.printf("4º Bimestre: %.2f\n", mediaBim4);
        System.out.printf("   Média do 2º Semestre: %.2f\n", mediaSem2);
        System.out.println("------------------------------------");


        System.out.printf("Média Final do Ano: %.2f\n", mediaFinal);
        System.out.println("------------------------------------");
    }
}