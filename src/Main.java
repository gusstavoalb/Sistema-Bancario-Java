import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double saldo = 0;
        int opcao;

        do {
            System.out.println("=== BANCO DIGITAL ===");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual: R$ " + saldo);
                    break;

                case 2:
                    System.out.print("Digite o valor do depósito: ");
                    double deposito = scanner.nextDouble();
                    saldo += deposito;
                    System.out.println("Depósito realizado!");
                    break;

                case 3:
                    System.out.print("Digite o valor do saque: ");
                    double saque = scanner.nextDouble();

                    if (saque <= saldo) {
                        saldo -= saque;
                        System.out.println("Saque realizado!");
                    } else {
                        System.out.println("Saldo insuficiente!");
                    }
                    break;

                case 4:
                    System.out.println("Obrigado por usar o banco!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        }       while (opcao != 4);

                scanner.close();














    }

}






















