import java.util.Scanner;
import jogo.Jogo;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("      BEM-VINDO AO JOGO DA FORCA   ");
        System.out.println("===================================\n");

        System.out.print("Digite seu nome: ");
        String nomeJogador = scanner.nextLine();

        if (nomeJogador.trim().isEmpty()) {
            nomeJogador = "Jogador";
        }

        Jogo jogo = new Jogo(nomeJogador);
        jogo.iniciar();

        scanner.close();
    }
}