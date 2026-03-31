import java.util.Scanner;

// Nome: Seu Nome
// Matrícula: Sua Matrícula

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero = -1;
        int soma = 0;

        while (numero != 0) {
            System.out.print("Digite um número (0 para encerrar): ");
            numero = sc.nextInt();
            soma += numero;
        }

        System.out.println("Soma total: " + soma);

        sc.close();
    }
}