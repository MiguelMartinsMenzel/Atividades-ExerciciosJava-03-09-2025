package LogicaExercicios;

import java.util.Scanner;

//Digitar para sair
public class Exercicio06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número (-1 para sair): ");
            numero = scanner.nextInt();
        } while (numero != -1);

        scanner.close();
        System.out.println("Programa encerrado.");
    }
}
