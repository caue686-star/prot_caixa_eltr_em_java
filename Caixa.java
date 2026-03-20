import java.util.Scanner;

public class Caixa {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int tentativa;
        int chance = 3;
        double saldo = 200.00;
        double valorSaque;
        int opcao;
        int senha = 3388;

        System.out.println("--------------------------");
        System.out.println("bem vindo(a) a este banco!");
        System.out.println("--------------------------");
        System.out.println("1- consultar saldo");
        System.out.println("2- realizar saque");
        System.out.println("3- depositar");
        System.out.println("4- sair");
        System.out.println("--------------------------");
        System.out.print("escolha uma: ");
        opcao = leitor.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("->Consultar Saldo<-");
                while (chance > 0) {
                    System.out.print("digite sua senha: ");
                    tentativa = leitor.nextInt();
                    if (tentativa == senha) {
                        System.out.println("senha correta!");
                        System.out.printf("seu saldo é de: R$ %.2f\n", saldo);
                        break;
                    } else {
                        chance--;
                        if (chance > 0) {
                            System.out.println("senha incorreta! tente novamente:");
                        } else {
                            System.out.println("acesso bloqueado!");
                            return;
                        }
                    }
                }
                break; // Importante: no Java o break no switch é essencial

            case 2:
                System.out.println("->Realizar Saque<-");
                System.out.println("notas disponiveis [2, 5, 10, 20, 50, 100, 200]");
                System.out.print("digite o valor do saque: R$");
                valorSaque = leitor.nextDouble();

                if (valorSaque > saldo) {
                    System.out.println("saldo insuficiente... :(");
                    return;
                }

                while (chance > 0) {
                    System.out.print("digite sua senha: ");
                    tentativa = leitor.nextInt();
                    if (tentativa == senha) {
                        System.out.println("senha correta!");
                        break;
                    } else {
                        chance--;
                        if (chance > 0) {
                            System.out.println("SENHA INCORRETA! tente novamente:");
                        } else {
                            System.out.println("ACESSO BLOQUEADO!");
                            return;
                        }
                    }
                }

                double sub = saldo - valorSaque;
                System.out.printf("saldo atual: R$%.2f\n", sub);

                int saqueInt = (int) valorSaque;
                if (saqueInt == 0) {
                    System.out.println("não ha cedula para sacar");
                } else {
                    System.out.printf("valor para cliente: R$%.2f\n", valorSaque);
                    System.out.println("distribuicao de notas:");

                    int[] notas = {200, 100, 50, 20, 10, 5, 2};
                    for (int nota : notas) {
                        int quantidadeNotas = saqueInt / nota;
                        if (quantidadeNotas > 0) {
                            System.out.println(quantidadeNotas + " nota(s) de R$" + nota);
                        }
                        saqueInt %= nota;
                    }

                    if (saqueInt > 0) {
                        System.out.println("restaram: R$" + saqueInt + " (entregue em moeda)");
                    }
                    System.out.println("agradecemos a preferencia!");
                }
                break;

            case 3:
                System.out.println("no momento ainda estou trabalhando nisso. desculpa!!!!");
                break;

            case 4:
                System.out.println("ate breve!");
                System.out.println("fechando...");
                System.exit(0);
                break;
                
            default:
                System.out.println("Opção inválida!");
        }
        leitor.close();
    }
}