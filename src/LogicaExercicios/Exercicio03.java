package LogicaExercicios;

import java.util.Scanner;

//Menu de produtos
public class Exercicio03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha uma categoria:");
        System.out.println("1 - Frutas");
        System.out.println("2 - Veículos");
        System.out.print("Digite a opção: ");
        int categoria = scanner.nextInt();

        switch (categoria) {
            case 1:
                System.out.println("Escolha uma fruta:");
                System.out.println("1 - Maçã");
                System.out.println("2 - Banana");
                System.out.print("Digite a opção: ");
                int fruta = scanner.nextInt();

                switch (fruta) {
                    case 1:
                        System.out.println("Você escolheu Maçã.");
                        break;
                    case 2:
                        System.out.println("Você escolheu Banana.");
                        break;
                    default:
                        System.out.println("Opção de fruta inválida.");
                        break;
                }
                break;

            case 2:
                System.out.println("Escolha um veículo:");
                System.out.println("1 - Carro");
                System.out.println("2 - Moto");
                System.out.print("Digite a opção: ");
                int veiculo = scanner.nextInt();

                switch (veiculo) {
                    case 1:
                        System.out.println("Você escolheu Carro.");
                        break;
                    case 2:
                        System.out.println("Você escolheu Moto.");
                        break;
                    default:
                        System.out.println("Opção de veículo inválida.");
                        break;
                }
                break;

            default:
                System.out.println("Categoria inválida.");
                break;
        }

        scanner.close();
    }
}
