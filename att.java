import java.util.Scanner;

public class Bancosimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 0.0;
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n=== BANCO ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar saldo");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            if (!sc.hasNextInt()) {
                System.out.println("Digite um número válido!");
                sc.next(); // limpa entrada inválida
                continue;
            }

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para depósito: ");
                    double deposito = sc.nextDouble();

                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito realizado!");
                    } else {
                        System.out.println("Valor inválido!");
                    }
                    break;

                case 2:
                    System.out.print("Digite o valor para saque: ");
                    double saque = sc.nextDouble();

                    if (saque > 0 && saque <= saldo) {
                        saldo -= saque;
                        System.out.println("Saque realizado!");
                    } else {
                        System.out.println("Saldo insuficiente ou valor inválido!");
                    }
                    break;

                case 3:
                    System.out.println("Saldo atual: R$ " + saldo);
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
