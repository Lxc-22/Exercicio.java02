import java.util.Scanner;

// Nome: Seu Nome
// Matrícula: Sua Matrícula

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double nota;

        System.out.print("Digite a nota (0 a 100): ");
        nota = sc.nextDouble();

        while (nota < 0 || nota > 100) {
            System.out.println("Nota inválida. Tente novamente.");
            nota = sc.nextDouble();
        }

        if (nota >= 90) {
            System.out.println("Conceito: A (Aprovado)");
        } else if (nota >= 75) {
            System.out.println("Conceito: B (Aprovado)");
        } else if (nota >= 60) {
            System.out.println("Conceito: C (Aprovado)");
        } else {
            System.out.println("Conceito: D (Reprovado)");
        }

        sc.close();
    }
}