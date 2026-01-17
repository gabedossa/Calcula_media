import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculadora de Média Aritmética ===");

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = scanner.nextDouble();

        System.out.print("Digite a quarta nota: ");
        double nota4 = scanner.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("\n=== Resultado ===");
        System.out.printf("Notas digitadas: %.1f, %.1f, %.1f, %.1f%n", nota1, nota2, nota3, nota4);
        System.out.printf("Média aritmética: %.2f%n", media);

        if (media >= 7.0) {
            System.out.println("Situação: Aprovado!");
        } else {
            System.out.println("Situação: Reprovado");
        }

        scanner.close();
    }
}