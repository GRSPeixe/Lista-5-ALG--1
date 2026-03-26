import java.util.Scanner;

public class Senhas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int senhaCorreta = 1234;
        int tentativa = 0;
        int senhaDigitada;

        while (tentativa < 3) {
            System.out.print("Senha: ");
            senhaDigitada = scanner.nextInt();

            if (senhaDigitada == senhaCorreta) {
                System.out.println("Acesso permitido");
                break;
            } else {
                tentativa++;
                if (tentativa == 3) {
                    System.out.println("Acesso bloqueado");
                }
            }
        }

        scanner.close();
    }
}