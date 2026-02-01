package jogo;

import java.util.Scanner;

import java.util.Scanner;

public class Jogo {
    private Jogador jogador;
    private Forca forca;
    private BancoDePalavras banco;
    private String palavraSorteada;
    private char[] palavraEscondida;
    private Scanner scanner;

    public Jogo(String nomeJogador) {
        this.jogador = new Jogador(nomeJogador);
        this.forca = new Forca();
        this.banco = new BancoDePalavras();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean continuarJogando = true;

        exibirCabecalho();

        while (continuarJogando) {
            prepararNovaRodada();

            while (forca.estaVivo() && !verificarVitoria()) {
                exibirInterface();
                processarJogada();
            }

            finalizarRodada();

            continuarJogando = perguntarSeContinua();
        }

        scanner.close();
        System.out.println("\n👋 Obrigado por jogar, " + jogador.getNome() + "! Até a próxima!");
    }

    private void prepararNovaRodada() {
        palavraSorteada = banco.sortearPalavra();
        palavraEscondida = new char[palavraSorteada.length()];

        for (int i = 0; i < palavraSorteada.length(); i++) {
            palavraEscondida[i] = '_';
        }

        jogador.limparLetrasTentadas();
        forca.reiniciar();

        System.out.println("\n===================================");
        System.out.println("       NOVA RODADA INICIADA!       ");
        System.out.println("===================================");
        System.out.println("A palavra tem " + palavraSorteada.length() + " letras.");
    }

    private void exibirInterface() {
        forca.exibirForca();
        exibirPalavraEscondida();
        jogador.exibirLetrasTentadas();
        forca.exibirStatus();
    }

    private void exibirPalavraEscondida() {
        System.out.print("\nPalavra: ");
        for (char c : palavraEscondida) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    private void processarJogada() {
        System.out.print("\nDigite uma letra: ");
        String entrada = scanner.nextLine().toUpperCase();

        if (!validarEntrada(entrada)) {
            return;
        }

        char letra = entrada.charAt(0);

        if (!jogador.tentarLetra(letra)) {
            System.out.println("⚠️  Você já tentou a letra '" + letra + "'. Tente outra!");
            return;
        }

        if (verificarLetra(letra)) {
            System.out.println("✅ Boa! A letra '" + letra + "' está na palavra!");
            atualizarPalavraEscondida(letra);
        } else {
            System.out.println("❌ Letra '" + letra + "' não encontrada!");
            forca.reduzirTentativa();
        }
    }

    private boolean validarEntrada(String entrada) {
        if (entrada.isEmpty()) {
            System.out.println("⚠️  Por favor, digite uma letra!");
            return false;
        }

        if (entrada.length() != 1) {
            System.out.println("⚠️  Digite apenas UMA letra!");
            return false;
        }

        char letra = entrada.charAt(0);
        if (!Character.isLetter(letra)) {
            System.out.println("⚠️  Por favor, digite uma LETRA válida!");
            return false;
        }

        return true;
    }

    private boolean verificarLetra(char letra) {
        for (int i = 0; i < palavraSorteada.length(); i++) {
            if (palavraSorteada.charAt(i) == letra) {
                return true;
            }
        }
        return false;
    }

    private void atualizarPalavraEscondida(char letra) {
        for (int i = 0; i < palavraSorteada.length(); i++) {
            if (palavraSorteada.charAt(i) == letra) {
                palavraEscondida[i] = letra;
            }
        }
    }

    private boolean verificarVitoria() {
        for (char c : palavraEscondida) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    private void finalizarRodada() {
        forca.exibirForca();
        exibirPalavraEscondida();

        if (verificarVitoria()) {
            System.out.println("\n🎉🎉🎉 PARABÉNS! VOCÊ VENCEU! 🎉🎉🎉");
        } else {
            System.out.println("\n💀 GAME OVER! VOCÊ PERDEU! 💀");
        }

        System.out.println("A palavra era: " + palavraSorteada);
    }

    private boolean perguntarSeContinua() {
        System.out.print("\nDeseja jogar novamente? (S/N): ");
        String resposta = scanner.nextLine().toUpperCase();
        return resposta.equals("S");
    }

    private void exibirCabecalho() {
        System.out.println("===================================");
        System.out.println("      BEM-VINDO AO JOGO DA FORCA   ");
        System.out.println("===================================\n");
    }
}