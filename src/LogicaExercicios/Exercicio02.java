package LogicaExercicios;

import java.util.Scanner;

//Aprovação do aluno
public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        double nota = scanner.nextDouble();

        System.out.print("Digite a frequência do aluno (em %): ");
        double frequencia = scanner.nextDouble();

        scanner.close();

        if (nota >= 7) {
            if (frequencia >= 75) {
                System.out.println("Aluno aprovado!");
            } else {
                System.out.println("Aluno reprovado por falta.");
            }
        } else {
            System.out.println("Aluno reprovado por nota.");
        }
    }
}