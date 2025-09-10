package LogicaExercicios;

//Encontre o numero 7
public class Exercicio09 {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 7) {
                System.out.println("Número 7 encontrado, saindo do laço.");
                break;
            }
            System.out.println(i);
        }
    }
}
