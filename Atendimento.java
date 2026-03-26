import java.util.Scanner;

public class Atendimento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int nota;
        int soma = 0;
        int quantidade = 0;

        System.out.print("Nota: ");
        nota = scanner.nextInt();

        while (nota != 0) {
            // Verifica se a nota é válida (1 a 5)
            if (nota >= 1 && nota <= 5) {
                soma += nota;
                quantidade++;
            } else {
                System.out.println("Nota inválida! Digite um valor entre 1 e 5.");
            }

            System.out.print("Nota: ");
            nota = scanner.nextInt();
        }

        if (quantidade > 0) {
            double media = (double) soma / quantidade;
            System.out.println("Média das avaliações: " + media);
        } else {
            System.out.println("Nenhuma avaliação registrada");
        }

        scanner.close();
    }
}