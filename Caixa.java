import java.util.Scanner;

public class Caixa {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Variáveis definidas
        int tentativa;
        int chance = 3;
        double saldo = 200.00;
        double valorSaque, valorDp, sub;
        int opcao;
        int senha = 3388;

        // Tela inicial
        System.out.println("--------------------------");
        System.out.println("Bem vindo(a) a este banco!");
        System.out.println("--------------------------");
        System.out.println("1- Consultar saldo");
        System.out.println("2- Realizar saque");
        System.out.println("3- Depositar");
        System.out.println("4- Sair");
        System.out.println("--------------------------");
        System.out.print("Escolha uma opção: ");
        opcao = leitor.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("->Consultar Saldo<-");
                while (chance > 0) {
                    System.out.print("Digite sua senha: ");
                    tentativa = leitor.nextInt();
                    if (tentativa == senha) {
                        System.out.println("Senha correta!");
                        System.out.printf("Seu saldo é de: R$ %.2f\n", saldo);
                        break; 
                    } else {
                        chance--;
                        if (chance > 0) {
                            System.out.println("Senha incorreta! Tente novamente:");
                        } else {
                            System.out.println("ACESSO BLOQUEADO!");
                            return;
                        }
                    }
                }
                break; // Importante para não entrar no Case 2 automaticamente

            case 2:
                System.out.println("->Realizar Saque<-");
                System.out.println("Notas disponíveis [2, 5, 10, 20, 50, 100, 200]");
                System.out.print("Digite o valor do saque: R$ ");
                valorSaque = leitor.nextDouble();

                if (valorSaque > saldo) {
                    System.out.println("Saldo insuficiente... :(");
                    return;
                }

                while (chance > 0) {
                    System.out.print("Digite sua senha: ");
                    tentativa = leitor.nextInt();
                    if (tentativa == senha) {
                        System.out.println("Senha correta!");
                        break;
                    } else {
                        chance--;
                        if (chance > 0) {
                            System.out.println("SENHA INCORRETA! Tente novamente:");
                        } else {
                            System.out.println("ACESSO BLOQUEADO!");
                            return;
                        }
                    }
                }

                sub = saldo - valorSaque;
                System.out.printf("Saldo atual: R$ %.2f\n", sub);

                int saqueInt = (int) valorSaque;
                if (saqueInt == 0) {
                    System.out.println("Não há cédula para sacar.");
                } else {
                    System.out.printf("Valor para cliente: R$ %.2f\n", valorSaque);
                    System.out.println("Distribuição de notas:");

                    int[] notas = {200, 100, 50, 20, 10, 5, 2};
                    for (int i = 0; i < 7; i++) {
                        int quantidadeNotas = saqueInt / notas[i];
                        if (quantidadeNotas > 0) {
                            System.out.println(quantidadeNotas + " nota(s) de R$" + notas[i]);
                        }
                        saqueInt = saqueInt % notas[i];
                    }
                    if (saqueInt > 0) {
                        System.out.println("Restaram: R$" + saqueInt + " (entregue em moedas)");
                    }
                    System.out.println("Agradecemos a preferência!");
                }
                break;

            case 3:
                System.out.println("->DEPÓSITO<-");
                System.out.print("Digite a quantia que deseja depositar: R$ ");
                valorDp = leitor.nextDouble();

                if (valorDp < 2) {
                    System.out.println("Você não pode depositar essa quantia!");
                    break;
                }

                while (chance > 0) {
                    System.out.print("Digite sua senha: ");
                    tentativa = leitor.nextInt();
                    if (tentativa == senha) {
                        System.out.println("Senha correta! Depósito feito!");
                        saldo = valorDp + saldo;
                        System.out.printf("Seu saldo atual é de: R$ %.2f\n", saldo);
                        break;
                    } else {
                        chance--;
                        if (chance > 0) {
                            System.out.print("SENHA INCORRETA! Tente novamente: ");
                        } else {
                            System.out.println("ACESSO BLOQUEADO!");
                        }
                    }
                }
                break;

            case 4:
                System.out.println("Até breve!");
                System.out.println("Fechando...\n");
                System.exit(0);
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
        leitor.close();
    }
}