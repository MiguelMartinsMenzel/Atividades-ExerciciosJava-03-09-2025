package LogicaExercicios;

import java.util.Scanner;

//Imprima se o número
public class Exercicio01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        scanner.close();

        if (numero > 0) {
            System.out.println("O número é Positivo.");
        } else if (numero == 0) {
            System.out.println("O número é 0.");
        } else {
            System.out.println("O número é Negativo.");
        }
    }
}