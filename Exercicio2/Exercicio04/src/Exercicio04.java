import java.util.Scanner;

// Nome: Seu Nome
// Matrícula: Sua Matrícula

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Valor inválido.");
        } else {
            int i = 1;
            while (i <= n) {
                System.out.println(i);
                i++;
            }
            System.out.println("Contagem concluída.");
        }

        sc.close();
    }
}