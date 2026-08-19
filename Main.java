import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        int pontosJogador = 0;
        int pontosComputador = 0;

        System.out.println("=================================");
        System.out.println("   PEDRA, PAPEL E TESOURA");
        System.out.println("=================================");

        while (true) {

            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Pedra");
            System.out.println("2 - Papel");
            System.out.println("3 - Tesoura");
            System.out.println("0 - Sair");

            System.out.print("Sua escolha: ");
            int jogador = teclado.nextInt();

            if (jogador == 0) {
                break;
            }

            if (jogador < 1 || jogador > 3) {
                System.out.println("❌ Opção inválida!");
                continue;
            }

            int computador = random.nextInt(3) + 1;

            System.out.println("\nVocê escolheu: " + nomeEscolha(jogador));
            System.out.println("Computador escolheu: " + nomeEscolha(computador));

            if (jogador == computador) {

                System.out.println("🤝 EMPATE!");

            } else if (
                (jogador == 1 && computador == 3) ||
                (jogador == 2 && computador == 1) ||
                (jogador == 3 && computador == 2)
            ) {

                System.out.println("🎉 VOCÊ GANHOU!");
                pontosJogador++;

            } else {

                System.out.println("💻 O COMPUTADOR GANHOU!");
                pontosComputador++;
            }

            System.out.println("\n------ PLACAR ------");
            System.out.println("Você: " + pontosJogador);
            System.out.println("Computador: " + pontosComputador);
            System.out.println("--------------------");
        }

        System.out.println("\n=================================");
        System.out.println("           FIM DE JOGO");
        System.out.println("=================================");

        System.out.println("Seu placar: " + pontosJogador);
        System.out.println("Computador: " + pontosComputador);

        if (pontosJogador > pontosComputador) {
            System.out.println("🏆 PARABÉNS! VOCÊ FOI O CAMPEÃO!");
        } else if (pontosComputador > pontosJogador) {
            System.out.println("💻 O COMPUTADOR VENCEU!");
        } else {
            System.out.println("🤝 TERMINOU EMPATADO!");
        }

        teclado.close();
    }

    public static String nomeEscolha(int escolha) {

        switch (escolha) {

            case 1:
                return "Pedra";

            case 2:
                return "Papel";

            case 3:
                return "Tesoura";

            default:
                return "Inválido";
        }
    }
}

